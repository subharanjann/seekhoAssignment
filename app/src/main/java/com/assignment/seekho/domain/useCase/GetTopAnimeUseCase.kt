package com.assignment.seekho.domain.useCase

import com.assignment.seekho.data.api.model.PaginatedAnimeResult
import com.assignment.seekho.domain.repository.JikanRepository
import com.assignment.seekho.util.Resource


internal class GetTopAnimeUseCase(
    private val repository: JikanRepository
) {
    suspend operator fun invoke(page: Int): Resource<PaginatedAnimeResult> {
        return repository.getTopAnimeList(page)
    }
}
