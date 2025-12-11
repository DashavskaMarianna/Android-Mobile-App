package com.example.lab7.data.remote

import com.example.lab7.data.model.TriviaQuestion
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.GenerationConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray

class AiTriviaService {

    private val model = Firebase.ai.generativeModel(
        modelName = "gemini-2.5-flash-lite",
        generationConfig = GenerationConfig.Builder()
            .setTemperature(0.7f)
            .setTopK(40)
            .setTopP(0.95f)
            .setMaxOutputTokens(1024)
            .build()
    )

    suspend fun generateTrivia(topic: String, count: Int = 5): List<TriviaQuestion> =
        withContext(Dispatchers.IO) {

            val prompt = """
                Згенеруй $count питань вікторини українською на тему: "$topic".
                Відповідь поверни ТІЛЬКИ як JSON-масив такого формату:
                [
                  {"question":"...","answer":"..."},
                  ...
                ]
            """.trimIndent()

            val response = model.generateContent(prompt).text ?: "[]"

            val start = response.indexOf('[')
            val end = response.lastIndexOf(']')
            val jsonArrayString =
                if (start != -1 && end != -1 && end > start) response.substring(start, end + 1)
                else "[]"

            val arr = JSONArray(jsonArrayString)
            val list = mutableListOf<TriviaQuestion>()

            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                list.add(
                    TriviaQuestion(
                        question = obj.optString("question"),
                        answer = obj.optString("answer")
                    )
                )
            }
            list
        }
}
