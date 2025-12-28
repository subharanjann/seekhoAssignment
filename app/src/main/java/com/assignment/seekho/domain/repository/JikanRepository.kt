package com.assignment.seekho.domain.repository

import com.assignment.seekho.data.api.model.PaginatedAnimeResult
import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.util.Resource

internal interface JikanRepository {

    suspend fun getTopAnimeList(
        page: Int
    ): Resource<PaginatedAnimeResult>
    suspend fun getAnimeDetails(animeId : Int): Resource<SelectedAnimeDetailedResponse>

}