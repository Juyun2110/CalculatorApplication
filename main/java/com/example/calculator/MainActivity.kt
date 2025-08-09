package com.example.calculator

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val input1 = findViewById<EditText>(R.id.input1);
        val input2= findViewById<EditText>(R.id.input2);
        val btnAdd = findViewById<Button>(R.id.btnAdd);
        val btnSubtract = findViewById<Button>(R.id.btnSubtract);
        val btnMultiplication = findViewById<Button>(R.id.btnMultiplication);
        val btnDivision = findViewById<Button>(R.id.btnDivision);
        val btnClear = findViewById<Button>(R.id.btnClear);
        val resultView = findViewById<TextView>(R.id.resultView);

        btnAdd.setOnClickListener {
            val num1 = input1.text.toString().toDoubleOrNull()
            val num2 = input2.text.toString().toDoubleOrNull()

            if(num1 != null && num2 != null)
            {
                resultView.text = "Result: ${num1 + num2}"
            }

            else
            {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnSubtract.setOnClickListener {
            val num1 = input1.text.toString().toDoubleOrNull()
            val num2 = input2.text.toString().toDoubleOrNull()

            if(num1 != null && num2 != null)
            {
                resultView.text = "Result ${num1 - num2}"
            }

            else
            {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnMultiplication.setOnClickListener {
            val num1 = input1.text.toString().toDoubleOrNull()
            val num2 = input2.text.toString().toDoubleOrNull()

            if(num1 != null && num2 != null)
            {
                resultView.text = "Result: ${num1 * num2}"
            }

            else
            {
                resultView.text = "Please enter valid numbers"
            }
        }

        btnDivision.setOnClickListener {
            val num1 = input1.text.toString().toDoubleOrNull()
            val num2 = input2.text.toString().toDoubleOrNull()

            if (num1 != null && num2 != null) {
                if (num2 == 0.0) {
                    resultView.text = "You can't divide by 0"
                } else {
                    resultView.text = "Result: ${num1 / num2}"
                }
            } else {
                resultView.text = "Please enter valid numbers"
            }
        }


        btnClear.setOnClickListener {
            input1.text.clear();
            input2.text.clear();
            resultView.text = "";
        }
    }
}