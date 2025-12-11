package com.example.lab3

import androidx.navigation3.runtime.NavKey

object ListKey : NavKey
data class DetailsKey(val destinationId: Int) : NavKey
