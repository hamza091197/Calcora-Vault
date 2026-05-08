package com.fury.stealthcalc.presentation.calculator

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.objecthunter.exp4j.ExpressionBuilder
import javax.inject.Inject
import android.content.SharedPreferences

data class HistoryItem(val expression: String, val result: String, val date: String)

@HiltViewModel
class CalculatorViewModel @Inject constructor(
    private val sharedPreferences: SharedPreferences
) : ViewModel() {

    private val _input = MutableStateFlow("")
    val input = _input.asStateFlow()

    private val _result = MutableStateFlow("")
    val result = _result.asStateFlow()

    // History State
    private val _history = MutableStateFlow<List<HistoryItem>>(emptyList())
    val history = _history.asStateFlow()

    private val _isCalculated = MutableStateFlow(false)
    val isCalculated = _isCalculated.asStateFlow()

    private val _isScientificMode = MutableStateFlow(false)
    val isScientificMode = _isScientificMode.asStateFlow()

    private val _isSecondMode = MutableStateFlow(false)
    val isSecondMode = _isSecondMode.asStateFlow()

    // Default to Degrees
    private val _isDegreesMode = MutableStateFlow(true)
    val isDegreesMode = _isDegreesMode.asStateFlow()

    private val _uiEvent = Channel<CalculatorUiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        loadHistory()
    }

    private fun loadHistory() {
        val historyStr = sharedPreferences.getString("calc_history", "") ?: ""
        if (historyStr.isNotEmpty()) {
            val items = historyStr.split(";;;").mapNotNull {
                val parts = it.split("|||")
                if (parts.size == 3) HistoryItem(parts[0], parts[1], parts[2]) else null
            }
            _history.value = items
        }
    }

    private fun saveHistory() {
        val historyStr = _history.value.joinToString(";;;") { "${it.expression}|||${it.result}|||${it.date}" }
        sharedPreferences.edit().putString("calc_history", historyStr).apply()
    }

    fun onAction(action: CalculatorAction) {
        when (action) {
            is CalculatorAction.Number -> {
                if (_isCalculated.value) {
                    _input.value = action.number
                    _isCalculated.value = false
                } else {
                    _input.update { it + action.number }
                }
                evaluateLive(_input.value)
            }
            is CalculatorAction.Operation -> {
                if (_isCalculated.value) {
                    if (_result.value == "Error" || _result.value.isBlank()) {
                        _input.value = ""
                    } else {
                        val resNum = _result.value.removePrefix("= ")
                        _input.value = resNum
                    }
                    _input.value = _input.value + action.operation
                    _isCalculated.value = false
                } else {
                    _input.update { it + action.operation }
                }
                evaluateLive(_input.value)
            }
            is CalculatorAction.Clear -> {
                _input.value = ""
                _result.value = ""
                _isCalculated.value = false
            }
            is CalculatorAction.ClearHistory -> {
                _history.value = emptyList()
                saveHistory()
            }
            is CalculatorAction.Delete -> {
                if (_isCalculated.value) {
                    _input.value = ""
                    _result.value = ""
                    _isCalculated.value = false
                } else if (_input.value.isNotEmpty()) {
                    _input.update { it.dropLast(1) }
                }
                evaluateLive(_input.value)
            }
            is CalculatorAction.Calculate -> performCalculation()
            is CalculatorAction.Decimal -> {
                if (_isCalculated.value) {
                    _input.value = "0."
                    _isCalculated.value = false
                } else {
                    val lastNumber = _input.value.split(Regex("[+\\-×÷\\^\\(]")).lastOrNull()
                    if (lastNumber != null && !lastNumber.contains(".")) {
                        _input.update { it + "." }
                    } else if (lastNumber.isNullOrEmpty()) {
                        _input.update { it + "0." }
                    }
                }
                evaluateLive(_input.value)
            }
            is CalculatorAction.Parentheses -> {
                if (_isCalculated.value) {
                    _input.value = ""
                    _isCalculated.value = false
                }
                _input.update { it + action.char }
                evaluateLive(_input.value)
            }
            is CalculatorAction.Function -> {
                if (_isCalculated.value) {
                    _input.value = ""
                    _isCalculated.value = false
                }
                _input.update { it + action.name + "(" }
                evaluateLive(_input.value)
            }
            is CalculatorAction.Constant -> {
                if (_isCalculated.value) {
                    _input.value = ""
                    _isCalculated.value = false
                }
                _input.update { it + action.name }
                evaluateLive(_input.value)
            }
            is CalculatorAction.ToggleScientificMode -> {
                _isScientificMode.value = !_isScientificMode.value
            }
            is CalculatorAction.ToggleSecondMode -> {
                _isSecondMode.value = !_isSecondMode.value
            }
            is CalculatorAction.ToggleAngleMode -> {
                _isDegreesMode.value = !_isDegreesMode.value
                // Re-evaluate since mode changed
                evaluateLive(_input.value)
            }
        }
    }

    fun setVaultPassword(password: String) {
        sharedPreferences.edit().putString("vault_password", password).apply()
    }

    private fun formatResult(res: Double): String {
        val longRes = res.toLong()
        if (res == longRes.toDouble()) {
            return longRes.toString()
        }
        // Use BigDecimal to avoid scientific notation and strip trailing zeros
        return java.math.BigDecimal.valueOf(res).stripTrailingZeros().toPlainString()
    }

    private fun evaluateLive(expressionString: String) {
        if (expressionString.isBlank()) {
            _result.value = ""
            return
        }
        val savedVaultPassword = sharedPreferences.getString("vault_password", null)
        if (savedVaultPassword != null && expressionString == savedVaultPassword) {
            _result.value = ""
            return
        }
        try {
            val expression = MathEvaluator.buildExpression(expressionString, _isDegreesMode.value)
            val res = expression.evaluate()
            _result.value = "= " + formatResult(res)
        } catch (e: Exception) {
            _result.value = ""
        }
    }

    private fun performCalculation() {
        val currentExpression = _input.value
        if (currentExpression.isBlank()) return

        val savedVaultPassword = sharedPreferences.getString("vault_password", null)
        if (savedVaultPassword != null && currentExpression == savedVaultPassword) {
            _input.value = ""
            viewModelScope.launch {
                _uiEvent.send(CalculatorUiEvent.NavigateToVault)
            }
            return
        }

        try {
            val expression = MathEvaluator.buildExpression(currentExpression, _isDegreesMode.value)
            val res = expression.evaluate()
            val finalResult = formatResult(res)

            // Add to History (Only valid calculations)
            val dateFormat = java.text.SimpleDateFormat("dd/MM/yyyy", java.util.Locale.getDefault())
            val dateStr = dateFormat.format(java.util.Date())
            val historyEntry = HistoryItem(currentExpression, finalResult, dateStr)

            if (_history.value.lastOrNull()?.expression != currentExpression) {
                _history.update { list ->
                    (list + historyEntry).takeLast(20) // Keep last 20
                }
                saveHistory()
            }

            // After calculation, keep _input.value as the expression
            // Set _result.value to the final evaluated result
            _result.value = "= $finalResult"
            _isCalculated.value = true

        } catch (e: Exception) {
            _result.value = "Error"
            _isCalculated.value = true
        }
    }

    // The function Navigation.kt calls on success
    fun onBiometricSuccess() {
        viewModelScope.launch {
            _uiEvent.send(CalculatorUiEvent.NavigateToVault)
        }
    }

    fun clearInput() {
        _input.value = ""
        _result.value = ""
    }
}