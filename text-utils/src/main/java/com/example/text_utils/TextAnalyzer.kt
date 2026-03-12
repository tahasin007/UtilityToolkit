package com.example.text_utils

class TextAnalyzer {

    fun wordCount(text: String): Int {

        if (text.isBlank()) {
            return 0
        }

        return text.trim().split("\\s+".toRegex()).size
    }

    fun charCount(text: String): Int {
        return text.length
    }

    fun containsWord(text: String, word: String): Boolean {
        return text.contains(word, ignoreCase = true)
    }

}