package com.example.text_utils

class TextFormatter {

    fun capitalize(text: String): String {
        return text.replaceFirstChar { it.uppercase() }
    }

    fun reverse(text: String): String {
        return text.reversed()
    }

    fun toUpper(text: String): String {
        return text.uppercase()
    }

}