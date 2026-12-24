    package ru.messenger.yata

    data class Chat(
        val id: Int,
        val chatName: String,
        val avatarUrl: String?,
        val lastSenderName: String? = null,
        val messageContent: String,
        val messageTime: String
    )