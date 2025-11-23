// File: AppAdapter.kt
// Path: app/src/main/java/com/example/playstore/AppAdapter.kt

package com.example.playstore

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class AppAdapter(
    private val apps: List<App>,
    private val viewType: Int
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val VIEW_TYPE_LIST = 1
        const val VIEW_TYPE_GRID = 2
    }

    inner class ListViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val iconCard: MaterialCardView = view.findViewById(R.id.iconCard)
        val iconText: TextView = view.findViewById(R.id.iconText)
        val appName: TextView = view.findViewById(R.id.appName)
        val appCategory: TextView = view.findViewById(R.id.appCategory)
        val appRating: TextView = view.findViewById(R.id.appRating)
        val appSize: TextView = view.findViewById(R.id.appSize)
        val starIcon: TextView = view.findViewById(R.id.starIcon)

        fun bind(app: App) {
            iconCard.setCardBackgroundColor(Color.parseColor(app.iconColor))
            iconText.text = app.name.firstOrNull()?.toString() ?: ""
            appName.text = app.name
            appCategory.text = app.category
            appRating.text = app.rating
            appSize.text = app.size
        }
    }

    inner class GridViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val iconCard: MaterialCardView = view.findViewById(R.id.gridIconCard)
        val appName: TextView = view.findViewById(R.id.gridAppName)

        fun bind(app: App) {
            iconCard.setCardBackgroundColor(Color.parseColor(app.iconColor))
            appName.text = app.name
        }
    }

    override fun getItemViewType(position: Int): Int = viewType

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == VIEW_TYPE_LIST) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_app_list, parent, false)
            ListViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_app_grid, parent, false)
            GridViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (holder) {
            is ListViewHolder -> holder.bind(apps[position])
            is GridViewHolder -> holder.bind(apps[position])
        }
    }

    override fun getItemCount() = apps.size
}