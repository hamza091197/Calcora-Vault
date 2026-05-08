package com.fury.stealthcalc.presentation

import android.annotation.SuppressLint
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.biometric.BiometricPrompt

import com.fury.stealthcalc.presentation.calculator.CalculatorScreen
import com.fury.stealthcalc.presentation.calculator.CalculatorUiEvent
import com.fury.stealthcalc.presentation.calculator.CalculatorViewModel
import com.fury.stealthcalc.presentation.vault.VaultScreen
import kotlinx.coroutines.flow.collectLatest

@SuppressLint("ContextCastToActivity")
@Composable
fun Navigation(themeViewModel: com.fury.stealthcalc.presentation.settings.ThemeViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "calculator_screen") {

        // 1. Calculator
        composable(
            "calculator_screen",
            exitTransition = {
                // When going to Vault, Slide Up out of view
                if (targetState.destination.route == "vault_screen") {
                    slideOutVertically(targetOffsetY = { -it }, animationSpec = tween(500))
                } else null
            },
            popEnterTransition = {
                // When coming back from Vault, Slide Down into view
                if (initialState.destination.route == "vault_screen") {
                    slideInVertically(initialOffsetY = { -it }, animationSpec = tween(500))
                } else null
            }
        ) {
            val viewModel: CalculatorViewModel = hiltViewModel()
            val context = LocalContext.current as FragmentActivity
            val executor = ContextCompat.getMainExecutor(context)

            // Setup Biometric (Commented out)
            /*val biometricPrompt = remember {
                BiometricPrompt(context, executor, object : BiometricPrompt.AuthenticationCallback() {
                    override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                        super.onAuthenticationSucceeded(result)
                        viewModel.onBiometricSuccess()
                    }
                })
            }
            val promptInfo = BiometricPrompt.PromptInfo.Builder()
                .setTitle("Stealth Access")
                .setSubtitle("Authenticate to access the Vault")
                .setNegativeButtonText("Cancel")
                .build()*/

            LaunchedEffect(true) {
                viewModel.uiEvent.collectLatest { event ->
                    when (event) {
                        is CalculatorUiEvent.ShowBiometricPrompt -> { /* biometricPrompt.authenticate(promptInfo) */ }
                        is CalculatorUiEvent.NavigateToVault -> navController.navigate("vault_screen")
                    }
                }
            }
            CalculatorScreen(
                viewModel = viewModel, 
                onNavigateToVault = {},
                onNavigateToSettings = { navController.navigate("settings_screen") }
            )
        }

        // 2. Vault List
        composable(
            "vault_screen",
            enterTransition = {
                if (initialState.destination.route == "calculator_screen") {
                    slideInVertically(initialOffsetY = { it }, animationSpec = tween(500))
                } else {
                    slideInHorizontally(initialOffsetX = { -it }) + fadeIn()
                }
            },
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { -it }) + fadeOut()
            },
            popEnterTransition = {
                slideInHorizontally(initialOffsetX = { -it }) + fadeIn()
            },
            popExitTransition = {
                slideOutVertically(targetOffsetY = { it }, animationSpec = tween(500))
            }
        ) {
            VaultScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToMediaViewer = { mediaId ->
                    navController.navigate("media_viewer_screen/$mediaId")
                }
            )
        }

        // 3. Media Viewer Screen
        composable(
            route = "media_viewer_screen/{mediaId}",
            arguments = listOf(
                navArgument(name = "mediaId") { type = NavType.IntType; defaultValue = -1 }
            ),
            enterTransition = {
                slideInHorizontally(initialOffsetX = { it }) + fadeIn()
            },
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
            },
            popExitTransition = {
                slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
            }
        ) { backStackEntry ->
            val mediaId = backStackEntry.arguments?.getInt("mediaId") ?: -1
            com.fury.stealthcalc.presentation.vault.MediaViewerScreen(
                mediaId = mediaId,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // 4. Settings Screen
        composable(
            "settings_screen",
            enterTransition = {
                slideInHorizontally(initialOffsetX = { it }) + fadeIn()
            },
            exitTransition = {
                slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
            },
            popExitTransition = {
                slideOutHorizontally(targetOffsetX = { it }) + fadeOut()
            }
        ) {
            com.fury.stealthcalc.presentation.settings.SettingsScreen(
                viewModel = themeViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}