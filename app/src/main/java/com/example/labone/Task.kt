package com.example.labone

class Task(val text: String) {
    fun completeTask(word: String): Int {
        return text.split(word).lastIndex
    }
}