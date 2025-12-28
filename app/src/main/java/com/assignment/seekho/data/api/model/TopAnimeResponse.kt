package com.assignment.seekho.data.api.model

import com.assignment.seekho.domain.model.AnimeUiModel

data class TopAnimeResponse(
    val `data`: List<TopAnimeResponseData>,
    val pagination: TopAnimeResponsePagination
)

data class TopAnimeResponsePagination(
    val current_page: Int,
    val has_next_page: Boolean,
    val items: TopAnimeResponseItems,
    val last_visible_page: Int
)
data class TopAnimeResponseItems(
    val count: Int,
    val per_page: Int,
    val total: Int
)

//temp verssion
data class PaginatedAnimeResult(
    val animeList: List<AnimeUiModel>,
    val currentPage: Int,
    val hasNextPage: Boolean
)


data class TopAnimeResponseData(
    val broadcast: TopAnimeResponseBroadcast,
    val demographics: List<TopAnimeResponseDemographic>,
    val duration: String,
    val episodes: Int,
    val favorites: Int,
    val genres: List<TopAnimeResponseGenre>,
    val images: TopAnimeResponseImages,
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
    val studios: List<TopAnimeResponseStudio>,
    val synopsis: String,
    val themes: List<TopAnimeResponseTheme>,
    val title: String,
    val title_english: String,
    val title_japanese: String,
    val title_synonyms: List<String>,
    val titles: List<TopAnimeResponseTitle>,
    val trailer: TopAnimeResponseTrailer,
    val type: String,
    val url: String,
    val year: Int
)




data class TopAnimeResponseBroadcast(
    val day: String,
    val string: String,
    val time: String,
    val timezone: String
)
data class TopAnimeResponseDemographic(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)
data class TopAnimeResponseGenre(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)
data class TopAnimeResponseImages(
    val jpg: TopAnimeResponseJpg,
    val webp: TopAnimeResponseWebp
)
data class TopAnimeResponseJpg(
    val image_url: String,
    val large_image_url: String,
    val small_image_url: String
)

data class TopAnimeResponseWebp(
    val image_url: String,
    val large_image_url: String,
    val small_image_url: String
)

data class TopAnimeResponseStudio(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)

data class TopAnimeResponseTheme(
    val mal_id: Int,
    val name: String,
    val type: String,
    val url: String
)

data class TopAnimeResponseTitle(
    val title: String,
    val type: String
)

data class TopAnimeResponseTrailer(
    val embed_url: String,
    val images: TopAnimeResponseImagesX,
    val url: String,
    val youtube_id: Any
)

data class TopAnimeResponseImagesX(
    val image_url: Any,
    val large_image_url: Any,
    val maximum_image_url: Any,
    val medium_image_url: Any,
    val small_image_url: Any
)