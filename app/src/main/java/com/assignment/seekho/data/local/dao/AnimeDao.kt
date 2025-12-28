package com.assignment.seekho.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.assignment.seekho.data.local.model.AnimeEntity


@Dao
interface AnimeDao {

    @Query("SELECT * FROM anime WHERE page = :page ORDER BY score DESC")
    suspend fun getAnimeByPage(page: Int): List<AnimeEntity>


    @Query("SELECT * FROM anime ORDER BY score DESC")
    suspend fun getAllAnime(): List<AnimeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAnime(anime: List<AnimeEntity>)

    @Query("DELETE FROM anime WHERE page = :page")
    suspend fun clearPage(page: Int)

    @Query("DELETE FROM anime")
    suspend fun clearAll()
}
