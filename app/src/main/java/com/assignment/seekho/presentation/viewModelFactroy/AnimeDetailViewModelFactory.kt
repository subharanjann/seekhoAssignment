package com.assignment.seekho.presentation.viewModelFactroy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.assignment.seekho.domain.useCase.GetAnimeDetailsUseCase
import com.assignment.seekho.presentation.viewModel.AnimeDetailViewModel


internal class AnimeDetailViewModelFactory(
    private val getAnimeDetailsUseCase: GetAnimeDetailsUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimeDetailViewModel::class.java)) {
            return AnimeDetailViewModel(getAnimeDetailsUseCase) as T
        }
        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}
