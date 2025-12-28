package com.assignment.seekho.presentation.composable.screen

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.assignment.seekho.domain.model.AnimeUiModel
import com.assignment.seekho.presentation.activity.AnimeDetailsActivity
import com.assignment.seekho.presentation.composable.AnimePoster
import com.assignment.seekho.presentation.composable.BottomStats
import com.assignment.seekho.presentation.composable.ErrorView
import com.assignment.seekho.presentation.composable.GenreRow
import com.assignment.seekho.presentation.composable.LoadingView
import com.assignment.seekho.presentation.composable.MetaRow
import com.assignment.seekho.presentation.composable.SearchTopBar
import com.assignment.seekho.presentation.viewModel.AnimeListViewModel
import com.assignment.seekho.util.Resource



@Composable
internal fun AnimeListScreen(vm: AnimeListViewModel,context : Context) {

    val state by vm.animeState.observeAsState(Resource.Loading())

    Scaffold(
        topBar = {
            SearchTopBar(
                title = "Seekho Anime",
                query = vm.searchQuery,
                onQueryChange = vm::onSearchQueryChange
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { padding ->

        Box(modifier = Modifier.padding(padding)) {
            when (state) {
                is Resource.Loading -> LoadingView()

                is Resource.Success -> {
                    AnimeList(
                        animeList = (state as Resource.Success).data,
                        onLoadMore = vm::loadNextPage,
                        context
                    )
                }

                is Resource.Error -> {
                    ErrorView((state as Resource.Error).message)
                }
            }
        }
    }
}



@Composable
fun AnimeList(
    animeList: List<AnimeUiModel>,
    onLoadMore: () -> Unit,
    context: Context
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 6.dp)
    ) {
        itemsIndexed(
            items = animeList,
            key = { _, item -> item.malId }
        ) { index, anime ->

            if (index == animeList.lastIndex) {
                LaunchedEffect(Unit) {
                    onLoadMore()
                }
            }

            AnimeCard(anime){
                val i = Intent(context,AnimeDetailsActivity::class.java)
                i.putExtra("animeId",anime.malId)
                context.startActivity(i)
            }
        }
    }
}

@Composable
fun AnimeCard(
    anime: AnimeUiModel,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .padding(horizontal = 6.dp, vertical = 4.dp)
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Row(
            modifier = Modifier
                .height(IntrinsicSize.Min)
        ) {


            AnimePoster(
                imageUrl = anime.imageUrl,
                modifier = Modifier
                    .width(120.dp)
                    .fillMaxHeight()
                    .clip(
                        RoundedCornerShape(
                            topStart = 22.dp,
                            bottomStart = 22.dp
                        )
                    )
            )

            Column(
                modifier = Modifier
                    .padding(14.dp)
                    .fillMaxWidth()
            ) {

                Text(
                    text = anime.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(6.dp))

                MetaRow(anime)

                Spacer(modifier = Modifier.height(6.dp))

                GenreRow(anime.genres)

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = anime.synopsis ?: "",
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(10.dp))

                BottomStats(anime)
            }
        }
    }
}



