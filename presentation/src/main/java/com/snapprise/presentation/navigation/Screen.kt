package com.snapprise.presentation.navigation

sealed class Screen(val route: String) {
    data object Kiosk : Screen("kiosk")
    data object Camera : Screen("camera")
    data object FilmType : Screen("film_type")
    data object Layout : Screen("layout")
    data object Editor : Screen("editor")
    data object Payment : Screen("payment")
    data object PrintQueue : Screen("print_queue")
    data object Gallery : Screen("gallery")
    data object Admin : Screen("admin")
    data object Onboarding : Screen("onboarding")
}
