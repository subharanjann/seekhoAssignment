package com.assignment.seekho.presentation.activity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

import androidx.lifecycle.ViewModelProvider
import com.assignment.seekho.R
import com.assignment.seekho.data.api.apiClient.ApiClient
import com.assignment.seekho.data.local.db.DatabaseProvider
import com.assignment.seekho.data.repository.JikanRepositoryImplementation
import com.assignment.seekho.domain.useCase.GetAnimeDetailsUseCase
import com.assignment.seekho.presentation.composable.screen.AnimeDetailScreen

import com.assignment.seekho.presentation.theme.SeekhoTheme
import com.assignment.seekho.presentation.viewModel.AnimeDetailViewModel
import com.assignment.seekho.presentation.viewModelFactroy.AnimeDetailViewModelFactory

class AnimeDetailsActivity : ComponentActivity() {
    private lateinit var viewModel: AnimeDetailViewModel



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setUpViewModel()
        fetchData()

        setContent {
            SeekhoTheme {
                AnimeDetailScreen(vm = viewModel){
                    onBackPressed()
                }
            }
        }
    }

    private fun fetchData() {
       val animeId = intent.getIntExtra("animeId",0)
        viewModel.loadAnimeDetails(animeId)
    }

    private fun setUpViewModel() {
        val apiService = ApiClient.getService()

        val database = DatabaseProvider.getDatabase(this)

        val repository = JikanRepositoryImplementation(
            apiService = apiService,
            animeDao = database.animeDao()
        )

        val getAnimeDetailsUseCase = GetAnimeDetailsUseCase(repository)

        val factory = AnimeDetailViewModelFactory(getAnimeDetailsUseCase)

        viewModel = ViewModelProvider(this, factory)[AnimeDetailViewModel::class.java]
    }
}