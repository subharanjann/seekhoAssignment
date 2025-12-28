package com.assignment.seekho.presentation.viewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.assignment.seekho.data.api.model.PaginatedAnimeResult
import com.assignment.seekho.domain.model.AnimeUiModel
import com.assignment.seekho.domain.useCase.GetTopAnimeUseCase
import com.assignment.seekho.util.Resource
import kotlinx.coroutines.launch

internal class AnimeListViewModel(
    private val getTopAnimeUseCase: GetTopAnimeUseCase
) : ViewModel() {

    private val _animeState = MutableLiveData<Resource<List<AnimeUiModel>>>(Resource.Loading())
    val animeState: LiveData<Resource<List<AnimeUiModel>>> = _animeState

    private val loadedAnime = mutableListOf<AnimeUiModel>()

    private var currentPage = 1
    private var isEndReached = false
    private var isRequestInProgress = false

    var searchQuery by mutableStateOf("")
        private set

    init {
        loadNextPage()
    }

    fun onSearchQueryChange(query: String) {
        searchQuery = query
        filterList()
    }

    fun loadNextPage() {
        if (isRequestInProgress || isEndReached) return

        isRequestInProgress = true
        _animeState.value = Resource.Loading()

        viewModelScope.launch {
            when (val result = getTopAnimeUseCase(currentPage)) {

                is Resource.Success -> {
                    loadedAnime.addAll(result.data.animeList)

                    isEndReached = !result.data.hasNextPage
                    currentPage++

                    filterList()
                }

                is Resource.Error -> {
                    _animeState.value = Resource.Error(result.message ?: "Error")
                }

                else -> Unit
            }

            isRequestInProgress = false
        }
    }

    private fun filterList() {
        val filtered = if (searchQuery.isBlank()) {
            loadedAnime
        } else {
            loadedAnime.filter {
                it.title.contains(searchQuery, ignoreCase = true)
            }
        }

        _animeState.value = Resource.Success(filtered)
    }
}
