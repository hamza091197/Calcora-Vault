package com.fury.stealthcalc.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: ThemeViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val themeState by viewModel.themeState.collectAsState()

    val presetColors = listOf(
        0xFFFF9500, // Orange
        0xFF007AFF, // Blue
        0xFF34C759, // Green
        0xFFAF52DE, // Purple
        0xFFFF2D55  // Pink
    )

    val presetGradients = listOf(
        listOf(0xFFFF9500, 0xFFFF3B30), // Orange-Red
        listOf(0xFF007AFF, 0xFF5AC8FA), // Blue-Cyan
        listOf(0xFFAF52DE, 0xFFFF2D55), // Purple-Pink
        listOf(0xFF34C759, 0xFFFFCC00), // Green-Yellow
        listOf(0xFF8A2387, 0xFFE94057, 0xFFF27121), // Sunset
        listOf(0xFF00C9FF, 0xFF92FE9D), // Sea Weed
        listOf(0xFFfc4a1a, 0xFFf7b733), // Peach
        listOf(0xFF00b09b, 0xFF96c93d), // Citrus
        listOf(0xFFee0979, 0xFFff6a00), // Cherry
        listOf(0xFF8E2DE2, 0xFF4A00E0), // Mystic
        listOf(0xFF11998e, 0xFF38ef7d), // Emerald
        listOf(0xFFFC466B, 0xFF3F5EFB), // Neon
        listOf(0xFF3f2b96, 0xFFa8c0ff), // Midnight
        listOf(0xFFFDC830, 0xFFF37335), // Mango
        listOf(0xFF00c6ff, 0xFF0072ff), // Ocean
        listOf(0xFFf12711, 0xFFf5af19), // Flame
        listOf(0xFF654ea3, 0xFFeaafc8), // Ultra Violet
        listOf(0xFF02AAB0, 0xFF00CDAC), // Green Beach
        listOf(0xFFDA22FF, 0xFF9733EE), // Royal
        listOf(0xFFED213A, 0xFF93291E), // Ruby
        listOf(0xFFFF416C, 0xFFFF4B2B), // Rose Water
        listOf(0xFF4CB8C4, 0xFF3CD3AD), // Aqua
        listOf(0xFF1D976C, 0xFF93F9B9), // Mint
        listOf(0xFFFF512F, 0xFFDD2476)  // Crimson
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", color = MaterialTheme.colorScheme.onBackground) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Rounded.ArrowBack, contentDescription = "Back", tint = MaterialTheme.colorScheme.onBackground)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            // Dark Mode Toggle
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Dark Mode", color = MaterialTheme.colorScheme.onBackground, fontSize = 18.sp)
                Switch(
                    checked = themeState.isDarkMode,
                    onCheckedChange = { viewModel.setDarkMode(it) }
                )
            }

            Divider(color = Color.Gray.copy(alpha = 0.3f), modifier = Modifier.padding(vertical = 16.dp))

            // Solid / Gradient Toggle
            Row(
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Use Gradient Theme", color = MaterialTheme.colorScheme.onBackground, fontSize = 18.sp)
                Switch(
                    checked = themeState.isGradient,
                    onCheckedChange = { 
                        if (it) {
                            viewModel.setGradient(presetGradients[0])
                        } else {
                            viewModel.setPrimaryColor(presetColors[0])
                        }
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text("Select Theme Color", color = MaterialTheme.colorScheme.onBackground, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))

            if (themeState.isGradient) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(presetGradients) { gradient ->
                        val isSelected = themeState.gradientColors == gradient
                        val brush = Brush.linearGradient(gradient.map { Color(it) })
                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(CircleShape)
                                .background(brush)
                                .clickable { viewModel.setGradient(gradient) }
                                .border(
                                    width = if (isSelected) 3.dp else 0.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.onBackground else Color.Transparent,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Icon(Icons.Rounded.Check, contentDescription = "Selected", tint = Color.White)
                            }
                        }
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(4),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(presetColors) { colorLong ->
                        val isSelected = themeState.primaryColor == colorLong
                        Box(
                            modifier = Modifier
                                .aspectRatio(1f)
                                .clip(CircleShape)
                                .background(Color(colorLong))
                                .clickable { viewModel.setPrimaryColor(colorLong) }
                                .border(
                                    width = if (isSelected) 3.dp else 0.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.onBackground else Color.Transparent,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (isSelected) {
                                Icon(Icons.Rounded.Check, contentDescription = "Selected", tint = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}
