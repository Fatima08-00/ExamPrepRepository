package com.example.progresstrackermodule

data class SubjectProgress(
    val name: String,
    val scoreText: String, // e.g., "75/100 Marks"
    val progress: Int      // 0..100
)
