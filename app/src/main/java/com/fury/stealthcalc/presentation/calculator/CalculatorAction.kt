package com.fury.stealthcalc.presentation.calculator

/**
 * Defines all possible actions a user can take on the Calculator screen.
 * This sealed class ensures exhaustive handling of events in the ViewModel.
 */
sealed class CalculatorAction {
    /** Appends a number to the current input. */
    data class Number(val number: String) : CalculatorAction()
    
    /** Appends a mathematical operation (+, -, *, /) to the current input. */
    data class Operation(val operation: String) : CalculatorAction()
    
    /** Clears the entire current input and live result. */
    object Clear : CalculatorAction()
    
    /** Deletes the last character from the current input. */
    object Delete : CalculatorAction()
    
    /** Evaluates the current expression and shifts it to the history list. */
    object Calculate : CalculatorAction()
    
    /** Appends a decimal point to the current number block. */
    object Decimal : CalculatorAction()
    
    /** Clears the persisted calculator history. */
    object ClearHistory : CalculatorAction()
    
    /** Appends an opening or closing parenthesis. */
    data class Parentheses(val char: String) : CalculatorAction()
    
    /** Appends a mathematical function (e.g., sin, cos, tan, lg, ln). */
    data class Function(val name: String) : CalculatorAction()
    
    /** Appends a mathematical constant (e.g., π, e). */
    data class Constant(val name: String) : CalculatorAction()
    
    /** Toggles the display between the Standard and Scientific keypads. */
    object ToggleScientificMode : CalculatorAction()
    
    /** Toggles the secondary (inverse) functions on the Scientific keypad. */
    object ToggleSecondMode : CalculatorAction()
    
    /** Toggles the trigonometric evaluation mode between Degrees and Radians. */
    object ToggleAngleMode : CalculatorAction()
}
