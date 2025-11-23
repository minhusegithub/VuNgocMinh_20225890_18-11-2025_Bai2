// File: EmailAdapter.kt
// Path: app/src/main/java/com/example/gmailclone/EmailAdapter.kt

package com.example.gmailclone

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class EmailAdapter(
    private val emails: List<Email>,
    private val onStarClick: (Email, Int) -> Unit
) : RecyclerView.Adapter<EmailAdapter.EmailViewHolder>() {

    inner class EmailViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val avatarCard: MaterialCardView = view.findViewById(R.id.avatarCard)
        val avatarText: TextView = view.findViewById(R.id.avatarText)
        val senderName: TextView = view.findViewById(R.id.senderName)
        val subject: TextView = view.findViewById(R.id.subject)
        val preview: TextView = view.findViewById(R.id.preview)
        val time: TextView = view.findViewById(R.id.time)
        val starIcon: ImageView = view.findViewById(R.id.starIcon)
        val hasAttachment: TextView = view.findViewById(R.id.hasAttachment)

        fun bind(email: Email, position: Int) {
            avatarText.text = email.avatarLetter
            avatarCard.setCardBackgroundColor(Color.parseColor(email.avatarColor))
            senderName.text = email.senderName
            subject.text = email.subject
            preview.text = email.preview
            time.text = email.time

            // Hiển thị icon đính kèm cho email đầu tiên (sử dụng emoji 📎)
            hasAttachment.visibility = if (position == 0) View.VISIBLE else View.GONE

            starIcon.setImageResource(
                if (email.isStarred) android.R.drawable.star_big_on
                else android.R.drawable.star_big_off
            )

            starIcon.setOnClickListener {
                onStarClick(email, position)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EmailViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_email, parent, false)
        return EmailViewHolder(view)
    }

    override fun onBindViewHolder(holder: EmailViewHolder, position: Int) {
        holder.bind(emails[position], position)
    }

    override fun getItemCount() = emails.size
}