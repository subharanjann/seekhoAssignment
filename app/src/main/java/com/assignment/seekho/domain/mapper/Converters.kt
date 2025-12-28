package com.assignment.seekho.domain.mapper

import androidx.room.TypeConverter

class Converters {

    @TypeConverter
    fun fromGenreList(genres: List<String>?): String {
        return genres?.joinToString(",") ?: ""
    }

    @TypeConverter
    fun toGenreList(data: String?): List<String> {
        return data
            ?.takeIf { it.isNotBlank() }
            ?.split(",")
            ?: emptyList()
    }
}
