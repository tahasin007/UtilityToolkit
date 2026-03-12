package com.example.math_utils

class AdvancedMath {

    fun factorial(n: Int): Long {

        var result = 1L

        for (i in 1..n) {
            result *= i
        }

        return result
    }

    fun isPrime(n: Int): Boolean {

        if (n <= 1) return false

        for (i in 2 until n) {
            if (n % i == 0) {
                return false
            }
        }

        return true
    }

}