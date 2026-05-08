package com.fury.stealthcalc.presentation.calculator

import android.content.res.Configuration
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccessibilityNew
import androidx.compose.material.icons.rounded.AccessTime
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.CropSquare
import androidx.compose.material.icons.rounded.DateRange
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.LooksOne
import androidx.compose.material.icons.rounded.MonitorWeight
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.OpenInFull
import androidx.compose.material.icons.rounded.Paid
import androidx.compose.material.icons.rounded.Savings
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Storage
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.FlipToBack
import androidx.compose.material.icons.rounded.Thermostat
import androidx.compose.material.icons.rounded.ViewInAr
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material.icons.rounded.OpenInFull
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.TextButton
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.fury.stealthcalc.ui.theme.*
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.systemBars
import com.fury.stealthcalc.presentation.calculator.components.CalculatorTopBar

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = hiltViewModel(),
    onNavigateToVault: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val input by viewModel.input.collectAsState()
    val result by viewModel.result.collectAsState()
    val history by viewModel.history.collectAsState()
    val isCalculated by viewModel.isCalculated.collectAsState()
    val isScientificMode by viewModel.isScientificMode.collectAsState()
    val isSecondMode by viewModel.isSecondMode.collectAsState()
    val isDegreesMode by viewModel.isDegreesMode.collectAsState()

    val historyListState = rememberLazyListState()
    val inputScrollState = rememberScrollState()
    val resultScrollState = rememberScrollState()

    var showHistoryScreen by rememberSaveable { mutableStateOf(false) }
    var isCalculatorMode by rememberSaveable { mutableStateOf(true) }
    var showSetVaultDialog by rememberSaveable { mutableStateOf(false) }

    // Auto-scroll to end when text bounds change
    LaunchedEffect(inputScrollState.maxValue) {
        inputScrollState.animateScrollTo(inputScrollState.maxValue)
    }
    LaunchedEffect(resultScrollState.maxValue) {
        resultScrollState.animateScrollTo(resultScrollState.maxValue)
    }

    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == Configuration.ORIENTATION_LANDSCAPE

    Box(modifier = Modifier.fillMaxSize()) {
        val isDarkMode = com.fury.stealthcalc.ui.theme.LocalIsDarkMode.current
        val gradientTheme = com.fury.stealthcalc.ui.theme.LocalGradientTheme.current
        val appBackgroundModifier = if (!isDarkMode) {
            if (gradientTheme != null) {
                Modifier.background(androidx.compose.ui.graphics.Brush.linearGradient(gradientTheme))
            } else {
                Modifier.background(androidx.compose.material3.MaterialTheme.colorScheme.primary)
            }
        } else {
            Modifier.background(Color.Black)
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .then(appBackgroundModifier)
                .windowInsetsPadding(WindowInsets.systemBars)
                .padding(16.dp)
        ) {
            CalculatorTopBar(
                isCalculatorMode = isCalculatorMode,
                onModeChange = { isCalculatorMode = it },
                onShowHistory = { showHistoryScreen = true },
                onSetVault = { showSetVaultDialog = true },
                onNavigateToSettings = onNavigateToSettings
            )

            if (isCalculatorMode) {
                if (isLandscape) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        // LEFT SIDE: History & Display
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(),
                            verticalArrangement = Arrangement.Top
                        ) {
                            // 1. INPUT & RESULT DISPLAY
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp),
                                horizontalAlignment = Alignment.End
                            ) {
                                Text(
                                    text = result,
                                    color = HistoryText,
                                    fontSize = 24.sp,
                                    textAlign = TextAlign.End,
                                    fontWeight = FontWeight.Light,
                                    maxLines = 1
                                )
                                Text(
                                    text = input.ifEmpty { "0" },
                                    color = TextWhite,
                                    fontSize = 40.sp,
                                    textAlign = TextAlign.End,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1,
                                    modifier = Modifier.horizontalScroll(inputScrollState)
                                )
                            }

                            // 2. HISTORY SECTION REMOVED FROM MAIN SCREEN
                            Spacer(modifier = Modifier.weight(1f))
                        }

                        // RIGHT SIDE: KEYPAD
                        Column(
                            modifier = Modifier
                                .weight(1.2f)
                                .fillMaxHeight(),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CalculatorButton(symbol = "C", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Clear) }
                                CalculatorIconButton(Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary, onClick = { viewModel.onAction(CalculatorAction.Delete) }) {
                                    Icon(imageVector = Icons.Rounded.Backspace, contentDescription = "Delete")
                                }
                                CalculatorButton(symbol = "%", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("%")) }
                                CalculatorButton(symbol = "÷", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("/")) }
                            }
                            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CalculatorButton(symbol = "7", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("7")) }
                                CalculatorButton(symbol = "8", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("8")) }
                                CalculatorButton(symbol = "9", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("9")) }
                                CalculatorButton(symbol = "×", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("*")) }
                            }
                            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CalculatorButton(symbol = "4", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("4")) }
                                CalculatorButton(symbol = "5", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("5")) }
                                CalculatorButton(symbol = "6", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("6")) }
                                CalculatorButton(symbol = "−", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("-")) }
                            }
                            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CalculatorButton(symbol = "1", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("1")) }
                                CalculatorButton(symbol = "2", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("2")) }
                                CalculatorButton(symbol = "3", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("3")) }
                                CalculatorButton(symbol = "+", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("+")) }
                            }
                            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                CalculatorIconButton(Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary, onClick = { /* Do nothing */ }) {
                                    Icon(imageVector = Icons.Rounded.FlipToBack, contentDescription = "Convert")
                                }
                                CalculatorButton(symbol = "0", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("0")) }
                                CalculatorButton(symbol = ".", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Decimal) }
                                CalculatorButton(symbol = "=", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.primary, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Calculate) }
                            }
                        }
                    }
                } else {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .padding(top = 8.dp),
                        verticalArrangement = Arrangement.Bottom
                    ) {

                        // 1. HISTORY SECTION REMOVED FROM MAIN SCREEN
                        Spacer(modifier = Modifier.weight(1f))
                        // 2. INPUT & RESULT DISPLAY
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 16.dp),
                            horizontalAlignment = Alignment.End
                        ) {
                            // Main Input (Large by default, Small when calculated)
                            val mainTextColor = if (!isDarkMode && gradientTheme != null) Color.White else androidx.compose.material3.MaterialTheme.colorScheme.onSurface
                            val inputFontSize = if (isCalculated) 18.sp else 32.sp
                            val inputColor = if (isCalculated) Color.Gray else mainTextColor
                            Text(
                                text = input.ifEmpty { "0" },
                                color = inputColor,
                                fontSize = inputFontSize,
                                textAlign = TextAlign.End,
                                fontWeight = FontWeight.Light,
                                maxLines = 1, // Prevents vertical overlap
                                modifier = Modifier.horizontalScroll(inputScrollState) // Fixes glitchy wrapping
                            )

                            Spacer(modifier = Modifier.height(2.dp))

                            // History/Live Result (Small by default, Large when calculated)
                            val resultFontSize = if (isCalculated) 32.sp else 18.sp
                            val resultColor = if (isCalculated) mainTextColor else Color.Gray
                            Text(
                                text = result,
                                color = resultColor,
                                fontSize = resultFontSize,
                                textAlign = TextAlign.End,
                                fontWeight = FontWeight.Light,
                                maxLines = 1,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(resultScrollState)
                            )
                        }

                        // 3. OPTIMIZED KEYPAD GRID
                        if (isScientificMode) {
                            ScientificKeypad(viewModel, isSecondMode, isDegreesMode, Modifier.weight(1.6f))
                        } else {
                            StandardKeypad(viewModel, Modifier.weight(1f))
                        }
                    }
                }
            } else {
                ConverterScreen()
            }
        } // closes main Column

        if (showHistoryScreen) {
            BackHandler {
                showHistoryScreen = false
                viewModel.onAction(CalculatorAction.Clear)
            }
            HistoryScreen(
                history = history,
                onBack = {
                    showHistoryScreen = false
                    viewModel.onAction(CalculatorAction.Clear)
                },
                onClear = { viewModel.onAction(CalculatorAction.ClearHistory) }
            )
        }

        if (showSetVaultDialog) {
            var newPassword by remember { mutableStateOf("") }
            AlertDialog(
                onDismissRequest = { showSetVaultDialog = false },
                title = { Text(text = "Set Vault Password", color = Color.White) },
                text = {
                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it },
                        label = { Text("Enter Numeric Password", color = Color.Gray) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        singleLine = true,
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        if (newPassword.isNotBlank()) {
                            viewModel.setVaultPassword(newPassword)
                            showSetVaultDialog = false
                        }
                    }) {
                        Text("Save", color = androidx.compose.material3.MaterialTheme.colorScheme.primary)
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showSetVaultDialog = false }) {
                        Text("Cancel", color = Color.Gray)
                    }
                },
                containerColor = androidx.compose.material3.MaterialTheme.colorScheme.surface
            )
        }
    } // closes Box
} // closes CalculatorScreen

