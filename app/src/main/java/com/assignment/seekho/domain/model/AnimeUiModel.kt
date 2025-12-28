package com.assignment.seekho.domain.model



data class AnimeUiModel(
    val malId: Int,
    val title: String,
    val imageUrl: String?,
    val episodes: Int?,
    val score: Double?,
    val type: String?,
    val synopsis: String?,
    val genres: List<String>,
    val rank: Int?,
    val favorites: Int?
)
