package com.example.gmailclone

data class Email(
    val avatarLetter: String,
    val senderName: String,
    val subject: String,
    val preview: String,
    val time: String,
    val avatarColor: String,
    var isStarred: Boolean = false
)