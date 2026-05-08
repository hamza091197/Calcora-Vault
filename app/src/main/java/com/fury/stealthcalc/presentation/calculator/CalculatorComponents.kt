package com.fury.stealthcalc.presentation.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculatorButton(
    symbol: String,
    modifier: Modifier = Modifier,
    backgroundColor: Color,
    textColor: Color,
    onClick: () -> Unit
) {
    // Dynamically calculate font size based on screen size to adapt to any device
    val configuration = LocalConfiguration.current
    val minDimension = minOf(configuration.screenWidthDp, configuration.screenHeightDp)
    val dynamicFontSize = (minDimension * 0.08).sp

    val gradientTheme = com.fury.stealthcalc.ui.theme.LocalGradientTheme.current
    val backgroundModifier = if (gradientTheme != null && backgroundColor == androidx.compose.material3.MaterialTheme.colorScheme.primary) {
        Modifier.background(androidx.compose.ui.graphics.Brush.linearGradient(gradientTheme))
    } else {
        Modifier.background(backgroundColor)
    }
    
    val currentTextColor = if (gradientTheme != null && textColor == androidx.compose.material3.MaterialTheme.colorScheme.primary) {
        // Text doesn't easily support brushes without experimental API, so just use the first color of the gradient as text color.
        gradientTheme[0]
    } else {
        textColor
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxHeight() // Fill available vertical space in the Row
            .clip(RoundedCornerShape(percent = 30))
            .then(backgroundModifier)
            .clickable { onClick() }
    ) {
        Text(
            text = symbol,
            fontSize = dynamicFontSize,
            color = currentTextColor,
            fontWeight = FontWeight.Medium
        )
    }
}

// Add this below your existing CalculatorButton function

@Composable
fun CalculatorIconButton(
    modifier: Modifier = Modifier,
    backgroundColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    icon: @Composable () -> Unit
) {
    val gradientTheme = com.fury.stealthcalc.ui.theme.LocalGradientTheme.current
    val backgroundModifier = if (gradientTheme != null && backgroundColor == androidx.compose.material3.MaterialTheme.colorScheme.primary) {
        Modifier.background(androidx.compose.ui.graphics.Brush.linearGradient(gradientTheme))
    } else {
        Modifier.background(backgroundColor)
    }
    
    val currentContentColor = if (gradientTheme != null && contentColor == androidx.compose.material3.MaterialTheme.colorScheme.primary) {
        gradientTheme[0]
    } else {
        contentColor
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxHeight() // Fill the row height
            .clip(RoundedCornerShape(percent = 30)) // Adaptive corner radius
            .then(backgroundModifier)
            .clickable { onClick() }
    ) {
        // Use CompositionLocal to force icon color
        CompositionLocalProvider(LocalContentColor provides currentContentColor) {
            icon()
        }
    }
}