package com.assignment.seekho.presentation.composable.screen

import android.content.Intent
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.assignment.seekho.R
import com.assignment.seekho.data.api.model.SelectedAnimeDetailedResponse
import com.assignment.seekho.domain.mapper.toUiModel
import com.assignment.seekho.domain.model.AnimeDetailUiModel
import com.assignment.seekho.presentation.composable.AnimePoster
import com.assignment.seekho.presentation.composable.ContentRatingBadge
import com.assignment.seekho.presentation.composable.ErrorView
import com.assignment.seekho.presentation.composable.GenreChip
import com.assignment.seekho.presentation.composable.PosterImage
import com.assignment.seekho.presentation.composable.LoadingView

import com.assignment.seekho.presentation.viewModel.AnimeDetailViewModel
import com.assignment.seekho.util.Resource


@Composable
internal fun AnimeDetailScreen(
    vm: AnimeDetailViewModel,
    onBack: () -> Unit
) {
    val state by vm.detailState.observeAsState(Resource.Loading())

    when (state) {

        is Resource.Loading -> {
            LoadingView()
        }

        is Resource.Error -> {
            ErrorView(
                message = (state as Resource.Error).message ?: "Failed to load details"
            )
        }

        is Resource.Success -> {

            val uiModel =
                (state as Resource.Success<SelectedAnimeDetailedResponse>)
                    .data
                    .toUiModel()

            AnimeDetailContent(
                anime = uiModel,
                onBack = onBack
            )
        }
    }
}


@Composable
fun AnimeDetailContent(
    anime: AnimeDetailUiModel,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
    ) {

        HeroSection(
            anime = anime,
            onBack = onBack
        )

        TitleSection(anime)
        GenreSection(anime.genres)

        SynopsisSection(anime)

        InfoSection(anime)

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun HeroSection(
    anime: AnimeDetailUiModel,
    onBack: () -> Unit
) {
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(16 / 9f)
    ) {

        PosterImage(
            imageUrl = anime.posterUrl?: anime.bannerImageUrl,
            modifier = Modifier.matchParentSize()
        )
        Log.d("testZ1","url stuff : ${anime.bannerImageUrl} or ${anime.posterUrl}")

        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.Black.copy(alpha = 0.55f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.75f)
                        )
                    )
                )
        )

        if (anime.trailerExternalUrl != null) {
            Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                Spacer(Modifier.height(24.dp))
                IconButton(
                    modifier = Modifier
                        .size(56.dp),
                    onClick = {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(anime.trailerExternalUrl)
                        )
                        context.startActivity(intent)
                    }
                ) {
                    Icon(
                        painter =painterResource(R.drawable.play),
                        contentDescription = "Play Trailer",
                        tint = Color.White,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

        }

        IconButton(
            onClick = onBack,
            modifier = Modifier
                .padding(12.dp,40.dp,12.dp,12.dp)
                .align(Alignment.TopStart)
        ) {
            Icon(
                painter = painterResource(R.drawable.back),
                contentDescription = "Back",
                tint = Color.White
            )
        }
    }
}





@Composable
fun TitleSection(
    anime: AnimeDetailUiModel
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 16.dp, vertical = 16.dp),
        verticalAlignment = Alignment.Top
    ) {

        PosterImage(
            imageUrl = anime.posterUrl,
            modifier = Modifier
                .width(110.dp)
                .height(165.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = anime.title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            anime.rating?.let {
                ContentRatingBadge(it)
                Spacer(modifier = Modifier.height(8.dp))
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    painter = painterResource(R.drawable.star),
                    contentDescription = null,
                    tint = Color(0xFFFFC107),
                    modifier = Modifier.size(16.dp)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Text(
                    text = String.format("%.2f", anime.score),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = buildString {
                    anime.type?.let { append(it) }
                    anime.episodes?.let {
                        if (isNotEmpty()) append(" • ")
                        append("$it ep")
                    }
                },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.65f)
            )
        }
    }
}

@Composable
fun GenreSection(genres: List<String>) {
    if (genres.isEmpty()) return

    Column(
        modifier = Modifier.padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Genres",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            genres.forEach { genre ->
                GenreChip(genre)
            }
        }
    }
}




@Composable
fun SynopsisSection(
    anime: AnimeDetailUiModel
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        Text(
            text = "Synopsis",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = anime.synopsis,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
            lineHeight = 20.sp
        )
    }
}

@Composable
fun InfoSection(
    anime: AnimeDetailUiModel
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        Text(
            text = "Details",
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(12.dp))

        InfoItem(
            icon = painterResource(R.drawable.status),
            label = "Status",
            value = anime.status
        )

        InfoItem(
            icon = painterResource(R.drawable.event),
            label = "Season",
            value = anime.season
        )

        InfoItem(
            icon = painterResource(R.drawable.date),
            label = "Year",
            value = anime.year?.toString()
        )

        InfoItem(
            icon = painterResource(R.drawable.movie),
            label = "Source",
            value = anime.source
        )

        InfoItem(
            icon = painterResource(R.drawable.business),
            label = "Studio",
            value = anime.studios.takeIf { it.isNotEmpty() }?.joinToString()
        )
    }
}

@Composable
fun InfoItem(
    icon: Painter,
    label: String,
    value: String?
) {
    if (value.isNullOrBlank()) return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Icon(
            painter = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(20.dp)
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
            )

            Text(
                text = value,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

