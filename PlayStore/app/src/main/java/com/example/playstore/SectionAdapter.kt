// File: SectionAdapter.kt
// Path: app/src/main/java/com/example/playstore/SectionAdapter.kt

package com.example.playstore

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SectionAdapter(
    private val sections: List<Section>
) : RecyclerView.Adapter<SectionAdapter.SectionViewHolder>() {

    inner class SectionViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val sectionTitle: TextView = view.findViewById(R.id.sectionTitle)
        val sponsoredLabel: TextView = view.findViewById(R.id.sponsoredLabel)
        val moreIcon: ImageView = view.findViewById(R.id.moreIcon)
        val appsRecyclerView: RecyclerView = view.findViewById(R.id.appsRecyclerView)
        val arrowIcon: ImageView = view.findViewById(R.id.arrowIcon)

        fun bind(section: Section) {
            sectionTitle.text = section.title

            // Hiển thị label "Sponsored" nếu có
            if (section.isSponsored) {
                sponsoredLabel.visibility = View.VISIBLE
                moreIcon.visibility = View.VISIBLE
                arrowIcon.visibility = View.GONE
            } else {
                sponsoredLabel.visibility = View.GONE
                moreIcon.visibility = View.GONE
                arrowIcon.visibility = View.VISIBLE
            }

            // Setup nested RecyclerView
            val appAdapter = if (section.isSponsored) {
                AppAdapter(section.apps, AppAdapter.VIEW_TYPE_LIST)
            } else {
                AppAdapter(section.apps, AppAdapter.VIEW_TYPE_GRID)
            }

            appsRecyclerView.layoutManager = if (section.isSponsored) {
                LinearLayoutManager(itemView.context, LinearLayoutManager.VERTICAL, false)
            } else {
                LinearLayoutManager(itemView.context, LinearLayoutManager.HORIZONTAL, false)
            }

            appsRecyclerView.adapter = appAdapter
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SectionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_section, parent, false)
        return SectionViewHolder(view)
    }

    override fun onBindViewHolder(holder: SectionViewHolder, position: Int) {
        holder.bind(sections[position])
    }

    override fun getItemCount() = sections.size
}