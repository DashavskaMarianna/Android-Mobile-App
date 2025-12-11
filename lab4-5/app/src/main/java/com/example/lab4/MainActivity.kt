package com.example.lab4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.lab4.ui.theme.Lab4Theme
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab4Theme {

                val backStack = remember { mutableStateListOf<Any>(SubjectsKey) }

                NavDisplay(
                    backStack = backStack,
                    entryProvider = entryProvider {

                        entry<SubjectsKey> {
                            val vm: SubjectsViewModel = koinViewModel()
                            vm.seedIfEmpty()

                            val subjects = vm.subjects.collectAsStateWithLifecycle()

                            SubjectsScreen(
                                subjects = subjects.value,
                                onSubjectClick = { s ->
                                    backStack.add(LabsKey(s.id, s.title))
                                }
                            )
                        }

                        entry<LabsKey> { key ->
                            val vm: LabsViewModel = koinViewModel(
                                key = "labs-${key.subjectId}",
                                parameters = { parametersOf(key.subjectId) }
                            )

                            val labs = vm.labs.collectAsStateWithLifecycle()

                            LabsScreen(
                                subjectTitle = key.subjectTitle,
                                labs = labs.value,
                                onBack = { backStack.removeLastOrNull() },
                                onStatusChange = vm::updateStatus,
                                onCommentChange = vm::updateComment
                            )
                        }
                    }
                )
            }
        }
    }
}
