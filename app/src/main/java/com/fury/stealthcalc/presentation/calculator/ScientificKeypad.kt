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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


/**
 * Renders the Scientific 5x7 Keypad layout.
 * Includes advanced mathematical functions, trigonometry, and logarithms.
 *
 * @param viewModel The view model to handle calculator actions.
 * @param isSecondMode Whether the secondary (inverse) functions are active.
 * @param isDegreesMode Whether the trigonometric functions use Degrees or Radians.
 * @param modifier The modifier to be applied to the keypad container.
 */
@Composable
fun ScientificKeypad(viewModel: CalculatorViewModel, isSecondMode: Boolean, isDegreesMode: Boolean, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        val sciSurface = androidx.compose.material3.MaterialTheme.colorScheme.surface
        val sciText = Color.Gray
        val standardText = androidx.compose.material3.MaterialTheme.colorScheme.onSurface
        val primary = androidx.compose.material3.MaterialTheme.colorScheme.primary

        // Row 1: 2nd, deg/rad, sin, cos, tan
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorButton(symbol = if (isSecondMode) "1st" else "2nd", Modifier.weight(1f), sciSurface, if(isSecondMode) primary else sciText) { viewModel.onAction(CalculatorAction.ToggleSecondMode) }
            CalculatorButton(symbol = if (isDegreesMode) "deg" else "rad", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.ToggleAngleMode) }
            CalculatorButton(symbol = "sin", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Function(if(isSecondMode) "asin" else "sin")) }
            CalculatorButton(symbol = "cos", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Function(if(isSecondMode) "acos" else "cos")) }
            CalculatorButton(symbol = "tan", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Function(if(isSecondMode) "atan" else "tan")) }
        }

        // Row 2: x^y, lg, ln, (, )
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorButton(symbol = "xʸ", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Operation("^")) }
            CalculatorButton(symbol = "lg", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Function("lg")) }
            CalculatorButton(symbol = "ln", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Function("ln")) }
            CalculatorButton(symbol = "(", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Parentheses("(")) }
            CalculatorButton(symbol = ")", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Parentheses(")")) }
        }

        // Row 3: √x, AC, ⌫, %, ÷
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorButton(symbol = "√x", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Function("√")) }
            CalculatorButton(symbol = "AC", Modifier.weight(1f), sciSurface, primary) { viewModel.onAction(CalculatorAction.Clear) }
            CalculatorIconButton(Modifier.weight(1f), sciSurface, primary, onClick = { viewModel.onAction(CalculatorAction.Delete) }) {
                Icon(imageVector = Icons.Rounded.Backspace, contentDescription = "Delete")
            }
            CalculatorButton(symbol = "%", Modifier.weight(1f), sciSurface, primary) { viewModel.onAction(CalculatorAction.Operation("%")) }
            CalculatorButton(symbol = "÷", Modifier.weight(1f), sciSurface, primary) { viewModel.onAction(CalculatorAction.Operation("÷")) }
        }

        // Row 4: x!, 7, 8, 9, ×
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorButton(symbol = "x!", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Operation("!")) }
            CalculatorButton(symbol = "7", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("7")) }
            CalculatorButton(symbol = "8", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("8")) }
            CalculatorButton(symbol = "9", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("9")) }
            CalculatorButton(symbol = "×", Modifier.weight(1f), sciSurface, primary) { viewModel.onAction(CalculatorAction.Operation("×")) }
        }

        // Row 5: 1/x, 4, 5, 6, −
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorButton(symbol = "1/x", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Operation("1/")) }
            CalculatorButton(symbol = "4", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("4")) }
            CalculatorButton(symbol = "5", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("5")) }
            CalculatorButton(symbol = "6", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("6")) }
            CalculatorButton(symbol = "−", Modifier.weight(1f), sciSurface, primary) { viewModel.onAction(CalculatorAction.Operation("−")) }
        }

        // Row 6: π, 1, 2, 3, +
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorButton(symbol = "π", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Constant("π")) }
            CalculatorButton(symbol = "1", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("1")) }
            CalculatorButton(symbol = "2", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("2")) }
            CalculatorButton(symbol = "3", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("3")) }
            CalculatorButton(symbol = "+", Modifier.weight(1f), sciSurface, primary) { viewModel.onAction(CalculatorAction.Operation("+")) }
        }

        // Row 7: [switch], e, 0, ., =
        Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            CalculatorIconButton(Modifier.weight(1f), sciSurface, primary, onClick = { viewModel.onAction(CalculatorAction.ToggleScientificMode) }) {
                Icon(imageVector = Icons.Rounded.FlipToBack, contentDescription = "Standard")
            }
            CalculatorButton(symbol = "e", Modifier.weight(1f), sciSurface, sciText) { viewModel.onAction(CalculatorAction.Constant("e")) }
            CalculatorButton(symbol = "0", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Number("0")) }
            CalculatorButton(symbol = ".", Modifier.weight(1f), sciSurface, standardText) { viewModel.onAction(CalculatorAction.Decimal) }
            CalculatorButton(symbol = "=", Modifier.weight(1f), primary, standardText) { viewModel.onAction(CalculatorAction.Calculate) }
        }
    }
}
