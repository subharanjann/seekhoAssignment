package com.assignment.seekho.domain.useCase

import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.domain.repository.JikanRepository
import com.assignment.seekho.util.Resource

internal class GetAnimeDetailsUseCase(
    private val repository: JikanRepository
) {
    suspend operator fun invoke(
        animeId: Int
    ): Resource<SelectedAnimeDetailedResponse> {
        return repository.getAnimeDetails(animeId)
    }
}
