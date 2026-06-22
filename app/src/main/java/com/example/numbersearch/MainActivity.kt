package com.example.closestnumber
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.numbersearch.ArraySearcher
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    companion object {
        private const val ARRAY_SIZE = 1000
        private const val MIN_VALUE = 1
        private const val MAX_VALUE = 10000
    }

    private lateinit var array: IntArray

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        array = generateRandomArray()

        val inputNumber = findViewById<EditText>(R.id.inputNumber)
        val buttonFind = findViewById<Button>(R.id.buttonFind)
        val textResult = findViewById<TextView>(R.id.textResult)

        buttonFind.setOnClickListener {
            val inputText = inputNumber.text.toString()
            if (inputText.isEmpty()) {
                showToast("Пожалуйста, введите число")
                return@setOnClickListener
            }

            val targetNumber = inputText.toIntOrNull()
            if (targetNumber == null) {
                showToast("Некорректный ввод")
                return@setOnClickListener
            }

            val nearest = ArraySearcher.findNearest(array, targetNumber)
            textResult.text = "Ближайшее число: $nearest"
        }
    }

    private fun generateRandomArray(): IntArray {
        val arr = IntArray(ARRAY_SIZE)
        for (i in arr.indices) {
            arr[i] = Random.nextInt(MIN_VALUE, MAX_VALUE + 1)
        }
        return arr
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
