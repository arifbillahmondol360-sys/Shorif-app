package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat

class MainActivity : AppCompatActivity() {

    private lateinit var tvExpression: TextView
    private lateinit var tvResult: TextView

    private var currentInput = ""
    private var firstOperand: Double? = null
    private var pendingOperator: String? = null
    private var justCalculated = false

    private val formatter = DecimalFormat("#.##########")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvExpression = findViewById(R.id.tvExpression)
        tvResult = findViewById(R.id.tvResult)

        val digitIds = mapOf(
            R.id.btn0 to "0",
            R.id.btn1 to "1",
            R.id.btn2 to "2",
            R.id.btn3 to "3",
            R.id.btn4 to "4",
            R.id.btn5 to "5",
            R.id.btn6 to "6",
            R.id.btn7 to "7",
            R.id.btn8 to "8",
            R.id.btn9 to "9"
        )

        for ((id, digit) in digitIds) {
            findViewById<Button>(id).setOnClickListener { onDigitClick(digit) }
        }

        findViewById<Button>(R.id.btnDot).setOnClickListener { onDotClick() }
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSubtract).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMultiply).setOnClickListener { onOperatorClick("×") }
        findViewById<Button>(R.id.btnDivide).setOnClickListener { onOperatorClick("÷") }
        findViewById<Button>(R.id.btnPercent).setOnClickListener { onPercentClick() }
        findViewById<Button>(R.id.btnEquals).setOnClickListener { onEqualsClick() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { onClearClick() }
        findViewById<Button>(R.id.btnBackspace).setOnClickListener { onBackspaceClick() }
    }

    private fun onDigitClick(digit: String) {
        if (justCalculated) {
            currentInput = ""
            justCalculated = false
        }
        if (currentInput == "0" && digit == "0") return
        currentInput = if (currentInput == "0") digit else currentInput + digit
        tvResult.text = currentInput
    }

    private fun onDotClick() {
        if (justCalculated) {
            currentInput = "0"
            justCalculated = false
        }
        if (!currentInput.contains(".")) {
            currentInput = if (currentInput.isEmpty()) "0." else "$currentInput."
            tvResult.text = currentInput
        }
    }

    private fun onOperatorClick(op: String) {
        val value = currentInput.toDoubleOrNull()
        if (value != null) {
            if (firstOperand != null && pendingOperator != null) {
                val computed = compute(firstOperand!!, value, pendingOperator!!)
                if (computed == null) {
                    showError()
                    return
                }
                firstOperand = computed
                tvResult.text = formatter.format(computed)
            } else {
                firstOperand = value
            }
            currentInput = ""
        } else if (firstOperand == null) {
            firstOperand = 0.0
        }

        pendingOperator = op
        justCalculated = false
        tvExpression.text = "${formatter.format(firstOperand)} $op"
    }

    private fun onPercentClick() {
        val value = currentInput.toDoubleOrNull() ?: return
        val percentValue = value / 100.0
        currentInput = formatter.format(percentValue)
        tvResult.text = currentInput
    }

    private fun onEqualsClick() {
        val op = pendingOperator ?: return
        val first = firstOperand ?: return
        val second = currentInput.toDoubleOrNull() ?: return

        val result = compute(first, second, op)
        if (result == null) {
            showError()
            return
        }

        tvExpression.text = "${formatter.format(first)} $op ${formatter.format(second)} ="
        tvResult.text = formatter.format(result)
        currentInput = formatter.format(result)
        firstOperand = null
        pendingOperator = null
        justCalculated = true
    }

    private fun onClearClick() {
        currentInput = ""
        firstOperand = null
        pendingOperator = null
        justCalculated = false
        tvExpression.text = ""
        tvResult.text = "0"
    }

    private fun onBackspaceClick() {
        if (justCalculated) return
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
            tvResult.text = if (currentInput.isEmpty()) "0" else currentInput
        }
    }

    private fun compute(a: Double, b: Double, op: String): Double? {
        return when (op) {
            "+" -> a + b
            "-" -> a - b
            "×" -> a * b
            "÷" -> if (b == 0.0) null else a / b
            else -> null
        }
    }

    private fun showError() {
        currentInput = ""
        firstOperand = null
        pendingOperator = null
        justCalculated = false
        tvExpression.text = ""
        tvResult.text = "Error"
    }
}
