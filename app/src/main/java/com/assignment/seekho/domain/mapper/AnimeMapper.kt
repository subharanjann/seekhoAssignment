package com.assignment.seekho.domain.mapper

import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.data.api.model.TopAnimeResponseData
import com.assignment.seekho.data.local.model.AnimeEntity
import com.assignment.seekho.domain.model.AnimeDetailUiModel
import com.assignment.seekho.domain.model.AnimeUiModel

class AnimeMapper {
}

fun TopAnimeResponseData.toEntity(page: Int): AnimeEntity {
    return AnimeEntity(
        malId = mal_id,
        page = page,
        title = title,
        imageUrl = images.jpg.image_url,
        episodes = episodes,
        score = score,
        type = type,
        synopsis = synopsis,
        genres = genres.map { it.name },
        rank = rank,
        favorites = favorites
    )
}

fun TopAnimeResponseData.toUiModel(): AnimeUiModel {
    return AnimeUiModel(
        malId = mal_id,
        title = title,
        imageUrl = images.jpg.image_url,
        episodes = episodes,
        score = score,
        type = type,
        synopsis = synopsis,
        genres = genres.map { it.name },
        rank = rank,
        favorites = favorites
    )
}


fun AnimeEntity.toUiModel(): AnimeUiModel {
    return AnimeUiModel(
        malId = malId,
        title = title,
        imageUrl = imageUrl,
        episodes = episodes,
        score = score,
        type = type,
        synopsis = synopsis,
        genres = genres,
        rank = rank,
        favorites = favorites
    )
}




fun SelectedAnimeDetailedResponse.toUiModel(): AnimeDetailUiModel {
    val anime = data
    val trailer = anime.trailer


    val embedUrl = trailer?.embed_url
        ?.takeIf { it.isNotBlank() }

    val externalTrailerUrl: String? = when {
        !trailer?.youtube_id.isNullOrBlank() -> {
            "https://www.youtube.com/watch?v=${trailer!!.youtube_id}"
        }

        !embedUrl.isNullOrBlank() -> {
            try {
                val videoId = embedUrl
                    .substringAfter("/embed/")
                    .substringBefore("?")
                    .takeIf { it.isNotBlank() }

                videoId?.let {
                    "https://www.youtube.com/watch?v=$it"
                }
            } catch (e: Exception) {
                null
            }
        }

        else -> null
    }


    return AnimeDetailUiModel(
        malId = anime.mal_id,
        title = anime.title,
        japaneseTitle = anime.title_japanese,
        posterUrl = anime.images.jpg.large_image_url,
        bannerImageUrl = anime.images.jpg.image_url,

        // 🔥 Trailer outputs
        trailerEmbedUrl = embedUrl,
        trailerExternalUrl = externalTrailerUrl,

        synopsis = anime.synopsis ?: "",
        score = anime.score ?: 0.0,
        episodes = anime.episodes,
        type = anime.type,
        rating = anime.rating,
        status = anime.status,
        season = anime.season,
        year = anime.year,
        studios = anime.studios.map { it.name },
        genres = anime.genres.map { it.name },
        source = anime.source
    )
}


