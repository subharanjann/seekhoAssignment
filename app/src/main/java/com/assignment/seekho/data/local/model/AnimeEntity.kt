package com.assignment.seekho.data.local.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "anime",
    indices = [Index(value = ["page"])]
)
data class AnimeEntity(
    @PrimaryKey val malId: Int,

    val page: Int,

    val title: String,
    val imageUrl: String?,
    val episodes: Int?,
    val score: Double?,
    val type: String?,
    val synopsis: String?,
    val genres: List<String>,
    val rank: Int?,
    val favorites: Int?
)
