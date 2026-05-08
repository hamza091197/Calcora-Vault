package com.fury.stealthcalc.presentation.calculator

import net.objecthunter.exp4j.Expression
import net.objecthunter.exp4j.ExpressionBuilder
import net.objecthunter.exp4j.function.Function
import net.objecthunter.exp4j.operator.Operator

/**
 * A utility object responsible for parsing and evaluating complex mathematical expressions.
 * It encapsulates the configuration of the `exp4j` engine, including custom operators
 * (like factorial) and trigonometric functions that respect Degrees/Radians modes.
 */
object MathEvaluator {

    /** Custom factorial operator handling expressions like 5! */
    private val factorial = object : Operator("!", 1, true, PRECEDENCE_POWER + 1) {
        override fun apply(vararg args: Double): Double {
            val arg = args[0].toInt()
            if (arg < 0) throw IllegalArgumentException("Factorial of negative number")
            var res = 1.0
            for (i in 1..arg) res *= i
            return res
        }
    }

    // Custom trigonometric functions for Degrees mode
    private val sind = object : Function("sind", 1) { override fun apply(vararg args: Double) = Math.sin(Math.toRadians(args[0])) }
    private val cosd = object : Function("cosd", 1) { override fun apply(vararg args: Double) = Math.cos(Math.toRadians(args[0])) }
    private val tand = object : Function("tand", 1) { override fun apply(vararg args: Double) = Math.tan(Math.toRadians(args[0])) }
    private val asind = object : Function("asind", 1) { override fun apply(vararg args: Double) = Math.toDegrees(Math.asin(args[0])) }
    private val acosd = object : Function("acosd", 1) { override fun apply(vararg args: Double) = Math.toDegrees(Math.acos(args[0])) }
    private val atand = object : Function("atand", 1) { override fun apply(vararg args: Double) = Math.toDegrees(Math.atan(args[0])) }

    /**
     * Builds an exp4j [Expression] from a given string, replacing UI symbols
     * with exp4j compatible functions and applying custom angle modes.
     *
     * @param exprStr The raw string expression from the UI (e.g. "sin(90)")
     * @param isDegreesMode True if trig functions should be evaluated in degrees.
     * @return A compiled exp4j Expression ready for evaluation.
     */
    fun buildExpression(exprStr: String, isDegreesMode: Boolean): Expression {
        var sanitized = exprStr
            .replace("×", "*")
            .replace("÷", "/")
            .replace("−", "-")
            .replace("π", "pi")
            .replace("lg", "log10")
            .replace("ln", "log")
            .replace("√", "sqrt")

        if (isDegreesMode) {
            sanitized = sanitized
                .replace("asin", "asind")
                .replace("acos", "acosd")
                .replace("atan", "atand")
                .replace("sin", "sind")
                .replace("cos", "cosd")
                .replace("tan", "tand")
        }

        return ExpressionBuilder(sanitized)
            .operator(factorial)
            .functions(sind, cosd, tand, asind, acosd, atand)
            .build()
    }
}
