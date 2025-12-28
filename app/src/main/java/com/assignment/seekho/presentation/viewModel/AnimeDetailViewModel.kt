package com.assignment.seekho.presentation.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.domain.useCase.GetAnimeDetailsUseCase
import com.assignment.seekho.util.Resource
import kotlinx.coroutines.launch


internal class AnimeDetailViewModel(
    private val getAnimeDetailsUseCase: GetAnimeDetailsUseCase
) : ViewModel() {

    private val _detailState = MutableLiveData<Resource<SelectedAnimeDetailedResponse>>(Resource.Loading())
    val detailState: LiveData<Resource<SelectedAnimeDetailedResponse>> = _detailState

    fun loadAnimeDetails(animeId: Int) {
        viewModelScope.launch {
            _detailState.value = Resource.Loading()

            val result = getAnimeDetailsUseCase(animeId)
            _detailState.value = result
        }
    }
}
