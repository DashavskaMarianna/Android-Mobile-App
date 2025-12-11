package com.example.lab7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.lab7.ui.theme.screens.GameScreen
import com.example.lab7.ui.theme.screens.WelcomeScreen
import com.example.lab7.ui.theme.Lab7Theme
import com.example.lab7.viewmodel.TriviaViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Lab7Theme {
                val navController = rememberNavController()
                val vm: TriviaViewModel = viewModel()

                NavHost(navController, startDestination = "welcome") {

                    composable("welcome") {
                        WelcomeScreen { topic ->
                            navController.navigate("game/${topic}")
                        }
                    }

                    composable(
                        route = "game/{topic}",
                        arguments = listOf(navArgument("topic") { type = NavType.StringType })
                    ) { backStackEntry ->
                        val topic = backStackEntry.arguments?.getString("topic") ?: ""
                        GameScreen(
                            topic = topic,
                            vm = vm,
                            onBack = {
                                vm.reset()
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
