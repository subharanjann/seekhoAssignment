package com.assignment.seekho.data.api.apiClient

import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.data.api.model.TopAnimeResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface ApiServiceInterface {


    @GET("top/anime")
    suspend fun getTopAnimeList(@Query("page") page: Int): Response<TopAnimeResponse>

    @GET("anime/{anime_id}")
    suspend fun getAnimeDetails(@Path("anime_id")animeId : Int): Response<SelectedAnimeDetailedResponse>

}