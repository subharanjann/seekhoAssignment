package com.assignment.seekho.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.assignment.seekho.data.local.model.AnimeEntity
import com.assignment.seekho.data.local.dao.AnimeDao
import com.assignment.seekho.domain.mapper.Converters


@Database(
    entities = [AnimeEntity::class],
    version = 1,
    exportSchema = false
)

@TypeConverters(Converters::class)
abstract class JikanDatabase : RoomDatabase() {

    abstract fun animeDao(): AnimeDao
}
