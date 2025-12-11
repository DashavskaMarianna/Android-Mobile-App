package com.example.lab7.data.repository

import com.example.lab7.data.model.TriviaQuestion
import com.example.lab7.data.remote.AiTriviaService

class TriviaRepository(
    private val service: AiTriviaService = AiTriviaService()
) {
    suspend fun getTrivia(topic: String, count: Int = 5): List<TriviaQuestion> {
        return service.generateTrivia(topic, count)
    }
}
