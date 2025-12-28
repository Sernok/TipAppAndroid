package com.example.tipcalculator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity  // ← ОСТАВИТЬ (для View)
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
class MainActivity : AppCompatActivity() {

    private lateinit var etBillAmount: EditText
    private lateinit var etCustomTip: EditText
    private lateinit var tvTipAmount: TextView
    private lateinit var tvTotalAmount: TextView
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Инициализация Views
        etBillAmount = findViewById(R.id.etBillAmount)
        etCustomTip = findViewById(R.id.etCustomTip)
        tvTipAmount = findViewById(R.id.tvTipAmount)
        tvTotalAmount = findViewById(R.id.tvTotalAmount)
        btnReset = findViewById(R.id.btnReset)

        // Обработчики кнопок с фиксированными процентами
        findViewById<Button>(R.id.btn10Percent).setOnClickListener { calculateTip(10.0) }
        findViewById<Button>(R.id.btn15Percent).setOnClickListener { calculateTip(15.0) }
        findViewById<Button>(R.id.btn20Percent).setOnClickListener { calculateTip(20.0) }

        // Обработчик для кастомного процента
        findViewById<Button>(R.id.btnCustomTip).setOnClickListener {
            val customTipText = etCustomTip.text.toString()
            if (customTipText.isNotEmpty()) {
                calculateTip(customTipText.toDouble())
            } else {
                Toast.makeText(this, "Введите процент", Toast.LENGTH_SHORT).show()
            }
        }

        // Кнопка сброса
        btnReset.setOnClickListener {
            resetCalculator()
        }
    }

    private fun calculateTip(tipPercentage: Double) {
        val billAmountText = etBillAmount.text.toString()

        if (billAmountText.isEmpty()) {
            Toast.makeText(this, "Введите сумму счета", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val billAmount = billAmountText.toDouble()

            // Расчет чаевых
            val tipAmount = billAmount * (tipPercentage / 100)
            val totalAmount = billAmount + tipAmount

            // Отображение результатов
            tvTipAmount.text = "Чаевые (${tipPercentage.toInt()}%): ${String.format("%.2f", tipAmount)}"
            tvTotalAmount.text = "Итого: ${String.format("%.2f", totalAmount)}"

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Некорректная сумма", Toast.LENGTH_SHORT).show()
        }
    }

    private fun resetCalculator() {
        etBillAmount.text.clear()
        etCustomTip.text.clear()
        tvTipAmount.text = "Чаевые: 0.0"
        tvTotalAmount.text = "Итого: 0.0"
    }
}