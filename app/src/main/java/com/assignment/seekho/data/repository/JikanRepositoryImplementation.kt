package com.assignment.seekho.data.repository

import com.assignment.seekho.data.api.apiClient.ApiServiceInterface
import com.assignment.seekho.data.api.model.PaginatedAnimeResult
import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.data.api.model.TopAnimeResponseData
import com.assignment.seekho.data.local.dao.AnimeDao
import com.assignment.seekho.data.local.model.AnimeEntity
import com.assignment.seekho.domain.mapper.toEntity
import com.assignment.seekho.domain.mapper.toUiModel
import com.assignment.seekho.domain.repository.JikanRepository
import com.assignment.seekho.util.Resource

internal class JikanRepositoryImplementation(
    private val apiService: ApiServiceInterface,
    private val animeDao: AnimeDao
) : JikanRepository {

    override suspend fun getTopAnimeList(
        page: Int
    ): Resource<PaginatedAnimeResult> {

        val cachedAnime = animeDao.getAnimeByPage(page)
        if (cachedAnime.isNotEmpty()) {
            return cachedSuccess(cachedAnime, page)
        }

        return fetchFromNetwork(page)
    }

    override suspend fun getAnimeDetails(
        animeId: Int
    ): Resource<SelectedAnimeDetailedResponse> {
        return safeApiCall {
            apiService.getAnimeDetails(animeId)
        }
    }

    private suspend fun fetchFromNetwork(
        page: Int
    ): Resource<PaginatedAnimeResult> {
        return try {
            val response = apiService.getTopAnimeList(page)

            if (!response.isSuccessful) {
                return Resource.Error("API error ${response.code()}")
            }

            val body = response.body()
                ?: return Resource.Error("Empty response body")

            cachePage(page, body.data)

            Resource.Success(
                PaginatedAnimeResult(
                    animeList = body.data.map { it.toUiModel() },
                    currentPage = body.pagination.current_page,
                    hasNextPage = body.pagination.has_next_page
                )
            )

        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Network error")
        }
    }

    private suspend fun cachePage(
        page: Int,
        data: List<TopAnimeResponseData>
    ) {
        animeDao.clearPage(page)
        animeDao.insertAnime(
            data.map { it.toEntity(page) }
        )
    }

    private fun cachedSuccess(
        cached: List<AnimeEntity>,
        page: Int
    ): Resource.Success<PaginatedAnimeResult> {
        return Resource.Success(
            PaginatedAnimeResult(
                animeList = cached.map { it.toUiModel() },
                currentPage = page,
                hasNextPage = true
            )
        )
    }


    private suspend fun <T> safeApiCall(
        call: suspend () -> retrofit2.Response<T>
    ): Resource<T> {
        return try {
            val response = call()
            if (response.isSuccessful) {
                response.body()?.let { Resource.Success(it) }
                    ?: Resource.Error("Empty response body")
            } else {
                Resource.Error("API error ${response.code()}")
            }
        } catch (e: Exception) {
            Resource.Error(e.localizedMessage ?: "Something went wrong")
        }
    }
}

