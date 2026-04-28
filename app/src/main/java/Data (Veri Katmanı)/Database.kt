package com.example.hava_durumu_uygulamas

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [RoomModel::class], version = 1, exportSchema = false)
abstract class HavaDurumuVeritabani : RoomDatabase() {

    abstract fun Database(): Dao

    companion object {
        @Volatile
        private var INSTANCE: HavaDurumuVeritabani? = null
        fun veritabaniniGetir(context: Context): HavaDurumuVeritabani {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HavaDurumuVeritabani::class.java,
                    "hava_durumu_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}