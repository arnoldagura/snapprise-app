package com.snapprise.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.snapprise.presentation.admin.AdminScreen
import com.snapprise.presentation.camera.CameraScreen
import com.snapprise.presentation.editor.EditorScreen
import com.snapprise.presentation.filmtype.FilmTypeScreen
import com.snapprise.presentation.gallery.GalleryScreen
import com.snapprise.presentation.kiosk.KioskScreen
import com.snapprise.presentation.layout.LayoutScreen
import com.snapprise.presentation.onboarding.OnboardingScreen
import com.snapprise.presentation.payment.PaymentScreen
import com.snapprise.presentation.printqueue.PrintQueueScreen

@Composable
fun SnappriseNavHost(
    navController: NavHostController,
    adminPin: String,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Kiosk.route,
        modifier = modifier
    ) {
        composable(Screen.Kiosk.route) {
            KioskScreen(
                onStartSession = { navController.navigate(Screen.FilmType.route) },
                onOpenAdmin = { navController.navigate(Screen.Admin.route) },
                adminPin = adminPin
            )
        }

        composable(Screen.FilmType.route) {
            FilmTypeScreen(
                onFilmTypeSelected = { navController.navigate(Screen.Layout.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Layout.route) {
            LayoutScreen(
                onLayoutSelected = { navController.navigate(Screen.Camera.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Camera.route) {
            CameraScreen(
                onPhotosCaptured = { navController.navigate(Screen.Editor.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Editor.route) {
            EditorScreen(
                onConfirm = { navController.navigate(Screen.Payment.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Payment.route) {
            PaymentScreen(
                onPaymentComplete = { navController.navigate(Screen.PrintQueue.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.PrintQueue.route) {
            PrintQueueScreen(
                onPrintComplete = { navController.navigate(Screen.Gallery.route) },
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Gallery.route) {
            GalleryScreen(
                onDone = {
                    navController.navigate(Screen.Kiosk.route) {
                        popUpTo(Screen.Kiosk.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Admin.route) {
            AdminScreen(
                onBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(
                onComplete = {
                    navController.navigate(Screen.Kiosk.route) {
                        popUpTo(Screen.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
