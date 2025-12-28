package com.assignment.seekho.presentation.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import com.assignment.seekho.data.api.apiClient.ApiClient
import com.assignment.seekho.data.local.db.DatabaseProvider
import com.assignment.seekho.data.repository.JikanRepositoryImplementation
import com.assignment.seekho.domain.useCase.GetTopAnimeUseCase
import com.assignment.seekho.presentation.composable.screen.AnimeListScreen
import com.assignment.seekho.presentation.theme.SeekhoTheme
import com.assignment.seekho.presentation.viewModel.AnimeListViewModel
import com.assignment.seekho.presentation.viewModelFactroy.AnimeListViewModelFactory

class MainActivity : ComponentActivity() {

    private lateinit var viewModel: AnimeListViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setUpViewModel()

        setContent {
            SeekhoTheme {
                AnimeListScreen(vm = viewModel,this@MainActivity)
            }
        }
    }

    private fun setUpViewModel() {
        val apiService = ApiClient.getService()

        val database = DatabaseProvider.getDatabase(this)

        val repository = JikanRepositoryImplementation(
            apiService = apiService,
            animeDao = database.animeDao()
        )

        val getTopAnimeUseCase = GetTopAnimeUseCase(repository)

        val factory = AnimeListViewModelFactory(getTopAnimeUseCase)

        viewModel = ViewModelProvider(this, factory)[AnimeListViewModel::class.java]
    }
}
