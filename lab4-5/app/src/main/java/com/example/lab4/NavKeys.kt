package com.example.lab4

import androidx.navigation3.runtime.NavKey

object SubjectsKey : NavKey
data class LabsKey(val subjectId: Long, val subjectTitle: String) : NavKey
