package com.example.gmail

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Ánh xạ RecyclerView
        val recyclerView: RecyclerView = findViewById(R.id.recycler_view_emails)

        // 2. Tạo dữ liệu mẫu
        val emailData = listOf(
            EmailItem("E", "Edurila.com", "$19 Only (First 10 spots) - Bestselling...", "12:34 PM", isRead = false, isStarred = true),
            EmailItem("C", "Chris Abad", "Help make Campaign Monitor better", "11:22 AM", isRead = true, isStarred = false),
            EmailItem("T", "Tuto.com", "8h de formation gratuite et les nouvea...", "11:04 AM", isRead = true, isStarred = false),
            EmailItem("S", "support", "Société OVH : suivi de vos services - hp...", "10:26 AM", isRead = false, isStarred = false),
            EmailItem("M", "Matt from Ionic", "The New Ionic Creator Is Here!", "10:15 AM", isRead = false, isStarred = true)
        )

        // 3. Thiết lập Layout Manager (Quản lý cách các item được sắp xếp)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 4. Thiết lập Adapter
        val adapter = EmailAdapter(emailData)
        recyclerView.adapter = adapter
    }
}