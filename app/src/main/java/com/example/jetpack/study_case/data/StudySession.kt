package com.example.jetpack.study_case.data

data class StudySession (
    val id: Int,
    val subject: String,
    val startTime: String,
    val endTime: String,
    val duration: Long,
    val notes: String
)