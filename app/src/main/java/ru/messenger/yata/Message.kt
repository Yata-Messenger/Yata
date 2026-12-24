package ru.messenger.yata

data class Message(
    val id: Int,
    val text: String,
    val time: String,
    val isIncoming: Boolean
)