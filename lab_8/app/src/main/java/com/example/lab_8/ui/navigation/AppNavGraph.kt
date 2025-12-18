package ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf
import ui.features.launch_details.LaunchDetailsScreen
import ui.features.launch_details.LaunchDetailsViewModel
import ui.features.launches.LaunchesScreen
import ui.features.launches.LaunchesViewModel
import com.example.lab_8.ui.features.rockets.RocketsScreen
import com.example.lab_8.ui.features.rockets.RocketsViewModel
import com.example.lab_8.ui.features.settings.SettingsScreen
import com.example.lab_8.ui.features.settings.SettingsViewModel

@Composable
fun AppNavGraph() {
    val nav = rememberNavController()

    NavHost(navController = nav, startDestination = Screen.Launches.route) {
        composable(Screen.Launches.route) {
            val vm: LaunchesViewModel = koinViewModel()
            LaunchesScreen(
                vm = vm,
                onOpenLaunch = { id -> nav.navigate(Screen.LaunchDetails.create(id)) },
                onOpenRockets = { nav.navigate(Screen.Rockets.route) },
                onOpenSettings = { nav.navigate(Screen.Settings.route) }
            )
        }

        composable(
            route = Screen.LaunchDetails.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStack ->
            val id = backStack.arguments?.getString("id")!!
            val vm: LaunchDetailsViewModel = koinViewModel { parametersOf(id) }
            LaunchDetailsScreen(vm = vm, onBack = { nav.popBackStack() })
        }

        composable(Screen.Rockets.route) {
            val vm: RocketsViewModel = koinViewModel()
            RocketsScreen(vm = vm, onBack = { nav.popBackStack() })
        }

        composable(Screen.Settings.route) {
            val vm: SettingsViewModel = koinViewModel()
            SettingsScreen(vm = vm, onBack = { nav.popBackStack() })
        }
    }
}
