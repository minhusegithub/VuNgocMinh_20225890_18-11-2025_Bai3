package com.example.playstore

data class App(
    val name: String,
    val category: String,
    val rating: String,
    val size: String,
    val iconColor: String
)

data class Section(
    val title: String,
    val apps: List<App>,
    val isSponsored: Boolean = false
)