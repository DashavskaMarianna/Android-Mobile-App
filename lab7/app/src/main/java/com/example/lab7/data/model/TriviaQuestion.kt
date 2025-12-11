package com.example.lab7.data.model

data class TriviaQuestion(
    val question: String,
    val answer: String,
    val isRevealed: Boolean = false
)
