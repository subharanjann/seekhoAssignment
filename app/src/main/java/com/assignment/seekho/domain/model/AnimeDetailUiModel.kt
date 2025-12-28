package com.assignment.seekho.domain.model


data class AnimeDetailUiModel(
    val malId: Int,
    val title: String,
    val japaneseTitle: String?,
    val posterUrl: String?,
    val bannerImageUrl: String?,
    val trailerEmbedUrl: String?,
    val trailerExternalUrl: String?,
    val synopsis: String,
    val score: Double,
    val episodes: Int?,
    val type: String?,
    val rating: String?,
    val status: String,
    val season: String?,
    val year: Int?,
    val studios: List<String>,
    val genres: List<String>,
    val source: String?
)

