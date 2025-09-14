package com.example.progresstrackermodule

data class TestAttempt(
    val date: String,          // e.g., "2025-09-14"
    val subject: String,       // e.g., "Quantitative Aptitude"
    val score: Int,            // 0..100
    val improved: Boolean? = null // true = improved, false = decreased, null = first attempt
) {
    val scoreText: String
        get() {
            val arrow = when (improved) {
                true -> " ↑"
                false -> " ↓"
                null -> ""
            }
            return "$score/100$arrow"
        }
}
