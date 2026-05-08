package com.fury.stealthcalc.presentation.calculator

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.FlipToBack
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


/**
 * Renders the Standard 4x5 Keypad layout.
 * Used for basic calculations when the scientific mode is inactive.
 *
 * @param viewModel The view model to handle calculator actions.
 * @param modifier The modifier to be applied to the keypad container.
 */
@Composable
fun StandardKeypad(viewModel: CalculatorViewModel, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Row 1: C, DEL, %, /
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CalculatorButton(symbol = "AC", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Clear) }
            CalculatorIconButton(Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary, onClick = { viewModel.onAction(CalculatorAction.Delete) }) {
                Icon(imageVector = Icons.Rounded.Backspace, contentDescription = "Delete")
            }
            CalculatorButton(symbol = "%", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("%")) }
            CalculatorButton(symbol = "÷", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("÷")) }
        }

        // Row 2: 7, 8, 9, *
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CalculatorButton(symbol = "7", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("7")) }
            CalculatorButton(symbol = "8", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("8")) }
            CalculatorButton(symbol = "9", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("9")) }
            CalculatorButton(symbol = "×", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("×")) }
        }

        // Row 3: 4, 5, 6, -
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CalculatorButton(symbol = "4", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("4")) }
            CalculatorButton(symbol = "5", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("5")) }
            CalculatorButton(symbol = "6", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("6")) }
            CalculatorButton(symbol = "−", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("−")) }
        }

        // Row 4: 1, 2, 3, +
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CalculatorButton(symbol = "1", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("1")) }
            CalculatorButton(symbol = "2", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("2")) }
            CalculatorButton(symbol = "3", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("3")) }
            CalculatorButton(symbol = "+", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary) { viewModel.onAction(CalculatorAction.Operation("+")) }
        }

        // Row 5: [switch], 0, ., =
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CalculatorIconButton(Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.primary, onClick = { viewModel.onAction(CalculatorAction.ToggleScientificMode) }) {
                Icon(imageVector = Icons.Rounded.FlipToBack, contentDescription = "Scientific")
            }
            CalculatorButton(symbol = "0", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Number("0")) }
            CalculatorButton(symbol = ".", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.surface, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Decimal) }
            CalculatorButton(symbol = "=", Modifier.weight(1f), androidx.compose.material3.MaterialTheme.colorScheme.primary, androidx.compose.material3.MaterialTheme.colorScheme.onSurface) { viewModel.onAction(CalculatorAction.Calculate) }
        }
    }
}
