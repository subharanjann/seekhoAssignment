package com.assignment.seekho.data.local.db

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: JikanDatabase? = null

    fun getDatabase(context: Context): JikanDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                JikanDatabase::class.java,
                "jikan_db"
            ).build().also { INSTANCE = it }
        }
    }
}
