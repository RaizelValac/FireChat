package com.example.firechat.data

data class Message(
    val id: String = "",
    val text: String = "",
    val senderId: String = "",
    val senderEmail: String = "",
    val timestamp: Long = 0
)