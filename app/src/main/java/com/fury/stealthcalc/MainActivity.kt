package com.fury.stealthcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import com.fury.stealthcalc.presentation.calculator.CalculatorScreen
import com.fury.stealthcalc.ui.theme.StealthCalcTheme
import dagger.hilt.android.AndroidEntryPoint
import com.fury.stealthcalc.presentation.Navigation
import androidx.activity.enableEdgeToEdge

import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import com.fury.stealthcalc.presentation.settings.ThemeViewModel

@AndroidEntryPoint
class MainActivity : FragmentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val themeViewModel: ThemeViewModel = hiltViewModel()
            val themeState by themeViewModel.themeState.collectAsState()

            StealthCalcTheme(
                darkTheme = themeState.isDarkMode,
                primaryColor = Color(themeState.primaryColor),
                isGradient = themeState.isGradient,
                gradientColors = themeState.gradientColors.map { Color(it) }
            ) {
                Navigation(themeViewModel)
            }
        }
    }
}