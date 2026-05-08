package com.fury.stealthcalc.presentation.settings

import android.content.SharedPreferences
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

data class ThemeState(
    val isDarkMode: Boolean = true,
    val primaryColor: Long = 0xFFFF9500, // PrimaryOrange
    val isGradient: Boolean = false,
    val gradientColors: List<Long> = listOf(0xFFFF9500, 0xFFFF5E00)
)

@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val sharedPreferences: SharedPreferences
) : ViewModel() {

    private val _themeState = MutableStateFlow(ThemeState())
    val themeState = _themeState.asStateFlow()

    init {
        loadTheme()
    }

    private fun loadTheme() {
        val isDarkMode = sharedPreferences.getBoolean("theme_dark_mode", true)
        val primaryColor = sharedPreferences.getLong("theme_primary_color", 0xFFFF9500)
        val isGradient = sharedPreferences.getBoolean("theme_is_gradient", false)
        val gradientColorsStr = sharedPreferences.getString("theme_gradient_colors", "4294939776,4294925824") ?: "4294939776,4294925824"
        val gradientColors = gradientColorsStr.split(",").map { it.toLong() }

        _themeState.value = ThemeState(
            isDarkMode = isDarkMode,
            primaryColor = primaryColor,
            isGradient = isGradient,
            gradientColors = gradientColors
        )
    }

    fun setDarkMode(isDark: Boolean) {
        sharedPreferences.edit().putBoolean("theme_dark_mode", isDark).apply()
        _themeState.update { it.copy(isDarkMode = isDark) }
    }

    fun setPrimaryColor(color: Long) {
        sharedPreferences.edit().putLong("theme_primary_color", color).apply()
        _themeState.update { it.copy(primaryColor = color, isGradient = false) }
        sharedPreferences.edit().putBoolean("theme_is_gradient", false).apply()
    }

    fun setGradient(colors: List<Long>) {
        val str = colors.joinToString(",")
        sharedPreferences.edit().putString("theme_gradient_colors", str).apply()
        sharedPreferences.edit().putBoolean("theme_is_gradient", true).apply()
        _themeState.update { it.copy(isGradient = true, gradientColors = colors) }
    }
}
