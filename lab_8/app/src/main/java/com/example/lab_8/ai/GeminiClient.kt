package ai

import android.content.Context
import com.google.ai.client.generativeai.GenerativeModel

class GeminiClient(context: Context) {

    // Тут ключ як параметр у функції.
    suspend fun summarize(apiKey: String, prompt: String): String {
        val model = GenerativeModel(
            modelName = "gemini-pro-latest",
            apiKey = apiKey
        )
        val res = model.generateContent(prompt)
        return res.text ?: "No response"
    }
}
