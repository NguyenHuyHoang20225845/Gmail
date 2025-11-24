package com.example.gmail

data class EmailItem(
    val senderInitial: String, // Chữ cái đầu của người gửi (E, C, T, S, M)
    val senderName: String,
    val subject: String,
    val timestamp: String,
    val isRead: Boolean, // Giả sử màu chữ đậm/nhạt để phân biệt
    var isStarred: Boolean // Trạng thái gắn sao
)