package com.example.gmail

import android.graphics.Color
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class EmailAdapter(private val emailList: List<EmailItem>) :
    RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    // 1. ViewHolder: Giữ các view trong mỗi item
    inner class EmailViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val avatar: TextView = itemView.findViewById(R.id.tv_initial_avatar)
        val senderName: TextView = itemView.findViewById(R.id.tv_sender_name)
        val subject: TextView = itemView.findViewById(R.id.tv_subject)
        val timestamp: TextView = itemView.findViewById(R.id.tv_timestamp)
        val star: ImageView = itemView.findViewById(R.id.iv_star)

        fun bind(email: EmailItem) {
            avatar.text = email.senderInitial
            senderName.text = email.senderName
            subject.text = email.subject
            timestamp.text = email.timestamp

            // Xử lý trạng thái đã đọc (màu chữ đậm/nhạt)
            if (email.isRead) {
                senderName.setTypeface(null, Typeface.NORMAL)
                subject.setTypeface(null, Typeface.NORMAL)
                subject.setTextColor(ContextCompat.getColor(itemView.context, android.R.color.darker_gray))
            } else {
                // Email chưa đọc: Tên người gửi và Tiêu đề đậm
                senderName.setTypeface(null, Typeface.BOLD)
                subject.setTypeface(null, Typeface.BOLD)
                subject.setTextColor(ContextCompat.getColor(itemView.context, android.R.color.black))
            }

            // Xử lý trạng thái gắn sao
            val starIcon = if (email.isStarred) R.drawable.ic_star_black_24dp else R.drawable.ic_star_border_black_24dp
            star.setImageResource(starIcon)
            star.setColorFilter(if (email.isStarred) Color.parseColor("#FFD600") else ContextCompat.getColor(itemView.context, android.R.color.darker_gray))

            // Xử lý sự kiện click vào ngôi sao
            star.setOnClickListener {
                email.isStarred = !email.isStarred // Đảo ngược trạng thái
                notifyItemChanged(adapterPosition) // Cập nhật lại item
            }
        }
    }

    // 2. onCreateViewHolder: Tạo ViewHolder (phồng layout)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_email, parent, false)
        return EmailViewHolder(view)
    }

    // 3. onBindViewHolder: Gán dữ liệu vào các view trong ViewHolder
    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        holder.bind(emailList[position])
    }

    // 4. getItemCount: Trả về số lượng item
    override fun getItemCount(): Int = emailList.size
}