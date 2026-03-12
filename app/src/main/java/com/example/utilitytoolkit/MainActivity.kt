package com.example.utilitytoolkit

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.math_utils.AdvancedMath
import com.example.math_utils.MathCalculator
import com.example.text_utils.TextAnalyzer
import com.example.text_utils.TextFormatter

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun main() {
        val calculator = MathCalculator()
        val advMath = AdvancedMath()
        val formatter = TextFormatter()
        val analyzer = TextAnalyzer()

        println("Addition: ${calculator.add(5, 3)}")
        println("Factorial: ${advMath.factorial(5)}")
        println(formatter.capitalize("multi module jar"))
        println("Word count: ${analyzer.wordCount("hello world from jar")}")
    }
}