// File: PlayStoreActivity.kt
// Path: app/src/main/java/com/example/playstore/PlayStoreActivity.kt

package com.example.playstore

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PlayStoreActivity : AppCompatActivity() {
    private lateinit var mainRecyclerView: RecyclerView
    private lateinit var sectionAdapter: SectionAdapter
    private val sections = mutableListOf<Section>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_playstore)

        mainRecyclerView = findViewById(R.id.mainRecyclerView)

        initData()
        setupRecyclerView()
    }

    private fun initData() {
        // Section 1: Suggested for you (Sponsored)
        val suggestedApps = listOf(
            App(
                name = "Mech Assemble: Zombie Swarm",
                category = "Action • Role Playing • Roguelike • Zombie",
                rating = "4.8",
                size = "624 MB",
                iconColor = "#8B0000"
            ),
            App(
                name = "MU: Hồng Hoả Đạo",
                category = "Role Playing",
                rating = "4.8",
                size = "339 MB",
                iconColor = "#8B0000"
            ),
            App(
                name = "War Inc: Rising",
                category = "Strategy • Tower defense",
                rating = "4.9",
                size = "231 MB",
                iconColor = "#FF8C00"
            )
        )
        sections.add(Section("Suggested for you", suggestedApps, true))

        // Section 2: Recommended for you
        val recommendedApps = listOf(
            App(
                name = "Suno - AI Music &",
                category = "",
                rating = "",
                size = "",
                iconColor = "#FF6347"
            ),
            App(
                name = "Claude by",
                category = "",
                rating = "",
                size = "",
                iconColor = "#D2691E"
            ),
            App(
                name = "DramaBox -",
                category = "",
                rating = "",
                size = "",
                iconColor = "#FF1493"
            ),
            App(
                name = "Pika",
                category = "",
                rating = "",
                size = "",
                iconColor = "#4169E1"
            )
        )
        sections.add(Section("Recommended for you", recommendedApps, false))
    }

    private fun setupRecyclerView() {
        sectionAdapter = SectionAdapter(sections)
        mainRecyclerView.layoutManager = LinearLayoutManager(this)
        mainRecyclerView.adapter = sectionAdapter
    }
}