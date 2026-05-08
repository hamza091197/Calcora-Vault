package com.fury.stealthcalc.presentation.calculator.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fury.stealthcalc.ui.theme.SurfaceDark

@Composable
fun CalculatorTopBar(
    isCalculatorMode: Boolean,
    onModeChange: (Boolean) -> Unit,
    onShowHistory: () -> Unit,
    onSetVault: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    var showMenu by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Spacer to maintain centered text layout instead of Expand Icon
        Spacer(modifier = Modifier.size(48.dp))

        val isDarkMode = com.fury.stealthcalc.ui.theme.LocalIsDarkMode.current
        val gradientTheme = com.fury.stealthcalc.ui.theme.LocalGradientTheme.current
        val activeTextColor = if (!isDarkMode && gradientTheme != null) Color.White else androidx.compose.material3.MaterialTheme.colorScheme.onBackground

        // Middle Texts
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Text(
                text = "Calculator",
                color = if (isCalculatorMode) activeTextColor else Color.Gray,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable { onModeChange(true) }
            )
            /*
            Text(
                text = "Converter",
                color = if (!isCalculatorMode) Color.White else Color.Gray,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable { onModeChange(false) }
            )
            */
        }

        // Three dots (Right) with Dropdown Menu
        Box {
            IconButton(onClick = { showMenu = !showMenu }) {
                Icon(
                    imageVector = Icons.Rounded.MoreVert,
                    contentDescription = "Options",
                    tint = activeTextColor
                )
            }
            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false },
                modifier = Modifier
                    .background(androidx.compose.material3.MaterialTheme.colorScheme.surface)
                    .width(160.dp)
            ) {
                DropdownMenuItem(
                    text = { Text("History", color = androidx.compose.material3.MaterialTheme.colorScheme.onSurface) },
                    onClick = {
                        showMenu = false
                        onShowHistory()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Set Vault", color = androidx.compose.material3.MaterialTheme.colorScheme.onSurface) },
                    onClick = {
                        showMenu = false
                        onSetVault()
                    }
                )
                DropdownMenuItem(
                    text = { Text("Settings", color = androidx.compose.material3.MaterialTheme.colorScheme.onSurface) },
                    onClick = {
                        showMenu = false
                        onNavigateToSettings()
                    }
                )
            }
        }
    }
}
