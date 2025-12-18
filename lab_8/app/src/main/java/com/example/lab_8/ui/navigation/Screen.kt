package ui.navigation

sealed class Screen(val route: String) {
    data object Launches : Screen("launches")
    data object LaunchDetails : Screen("launch_details/{id}") {
        fun create(id: String) = "launch_details/$id"
    }
    data object Rockets : Screen("rockets")
    data object Settings : Screen("settings")
}
