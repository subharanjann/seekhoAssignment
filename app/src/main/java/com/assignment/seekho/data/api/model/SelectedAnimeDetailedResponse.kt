package com.assignment.seekho.data.api.model

data class SelectedAnimeDetailedResponse(
    val `data`: SelectedAnimeDetailedResponseData
)
data class SelectedAnimeDetailedResponseData(

    val demographics: List<SelectedAnimeDetailedResponseDemographic>,
    val duration: String,
    val episodes: Int,
    val favorites: Int,
    val genres: List<SelectedAnimeDetailedResponseGenre>,
    val images: SelectedAnimeDetailedResponseImages,
    val mal_id: Int,
    val members: Int,
    val popularity: Int,
    val rank: Int,
    val rating: String,
    val score: Double,
    val scored_by: Int,
    val season: String,
    val source: String,
    val status: String,
    val studios: List<SelectedAnimeDetailedResponseStudio>,
    val synopsis: String,
    val themes: List<Any?>,
    val title: String,
    val title_english: String,
    val title_japanese: String,
    val title_synonyms: List<String>,
    val titles: List<SelectedAnimeDetailedResponseTitle>,
    val trailer: SelectedAnimeDetailedResponseTrailer,
    val type: String,
    val url: String,
    val year: Int
)

data class SelectedAnimeDetailedResponseDemographic(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)
data class SelectedAnimeDetailedResponseGenre(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)
data class SelectedAnimeDetailedResponseImages(
    val jpg: SelectedAnimeDetailedResponseJpg,
    val webp: SelectedAnimeDetailedResponseWebp
)
data class SelectedAnimeDetailedResponseJpg(
    val image_url: String,
    val large_image_url: String,
    val small_image_url: String
)
data class SelectedAnimeDetailedResponseWebp(
    val image_url: String,
    val large_image_url: String,
    val small_image_url: String
)

data class SelectedAnimeDetailedResponseStudio(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)
data class SelectedAnimeDetailedResponseTitle(
    val title: String,
    val type: String
)
data class SelectedAnimeDetailedResponseTrailer(
    val embed_url: String,
    val images: SelectedAnimeDetailedResponseImagesX,
    val url: String,
    val youtube_id: String
)
data class SelectedAnimeDetailedResponseImagesX(
    val image_url: String,
    val large_image_url: String,
    val maximum_image_url: String,
    val medium_image_url: String,
    val small_image_url: String
)