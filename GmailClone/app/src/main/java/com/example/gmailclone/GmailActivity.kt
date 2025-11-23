package com.example.gmailclone

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class GmailActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: EmailAdapter
    private val emailList = mutableListOf<Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gmail)

        recyclerView = findViewById(R.id.recyclerView)
        val fabCompose: FloatingActionButton = findViewById(R.id.fabCompose)

        initData()
        setupRecyclerView()

        fabCompose.setOnClickListener {
            // Xử lý khi nhấn nút soạn thư
        }
    }

    private fun initData() {
        emailList.addAll(listOf(
            Email(
                "E",
                "Edurila.com",
                "$19 Only (First 10 spots) - Bestselling...",
                "Are you looking to Learn Web Designin...",
                "12:34 PM",
                "#FFA726",
                false
            ),
            Email(
                "C",
                "Chris Abad",
                "Help make Campaign Monitor better",
                "Let us know your thoughts! No Images...",
                "11:22 AM",
                "#FF7043",
                false
            ),
            Email(
                "T",
                "Tuto.com",
                "8h de formation gratuite et les nouvea...",
                "Photoshop, SEO, Blender, CSS, WordPre...",
                "11:04 AM",
                "#66BB6A",
                false
            ),
            Email(
                "S",
                "support",
                "Société Ovh : suivi de vos services - hp...",
                "SAS OVH - http://www.ovh.com 2 rue K...",
                "10:26 AM",
                "#78909C",
                false
            ),
            Email(
                "M",
                "Matt from Ionic",
                "The New Ionic Creator Is Here!",
                "Announcing the all-new Creator, build...",
                "10:26 AM",
                "#66BB6A",
                false
            )
        ))
    }

    private fun setupRecyclerView() {
        adapter = EmailAdapter(emailList) { email, position ->
            // Xử lý khi nhấn vào email
            email.isStarred = !email.isStarred
            adapter.notifyItemChanged(position)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
}