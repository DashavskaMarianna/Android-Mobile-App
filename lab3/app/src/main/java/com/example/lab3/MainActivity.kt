package com.example.lab3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.lab3.ui.theme.Lab3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab3Theme {

                // Back stack (стек екранів)
                val backStack = remember { mutableStateListOf<Any>(ListKey) }

                // NavDisplay сам показує екран згідно backStack
                NavDisplay(
                    backStack = backStack,
                    entryProvider = entryProvider {

                        // Екран списку
                        entry<ListKey> {
                            DestinationListScreen(
                                destinations = sampleDestinations,
                                onDestinationClick = { dest ->
                                    backStack.add(DetailsKey(dest.id))
                                }
                            )
                        }

                        // Екран деталей
                        entry<DetailsKey> { key ->
                            val dest = sampleDestinations.first { it.id == key.destinationId }
                            DestinationDetailsScreen(
                                destination = dest,
                                onBack = { backStack.removeLastOrNull() }
                            )
                        }
                    }
                )
            }
        }
    }
}
