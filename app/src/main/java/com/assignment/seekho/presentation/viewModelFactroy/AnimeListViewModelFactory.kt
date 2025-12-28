package com.assignment.seekho.presentation.viewModelFactroy

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.assignment.seekho.domain.useCase.GetTopAnimeUseCase
import com.assignment.seekho.presentation.viewModel.AnimeListViewModel


internal class AnimeListViewModelFactory(
    private val getTopAnimeUseCase: GetTopAnimeUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AnimeListViewModel::class.java)) {
            return AnimeListViewModel(getTopAnimeUseCase) as T
        }
        throw IllegalArgumentException(
            "Unknown ViewModel class: ${modelClass.name}"
        )
    }
}
