package com.example.nallanudi.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.nallanudi.dao.WordDao
import com.example.nallanudi.data.Word
import com.example.nallanudi.dao.SavedDao
import com.example.nallanudi.data.SavedWord
@Database(entities = [Word::class, SavedWord::class], version = 2)
abstract class AppDatabase : RoomDatabase() {

    abstract fun wordDao(): WordDao
    abstract fun savedDao(): SavedDao

    companion object {
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nallanudi_db"
                )
                    .fallbackToDestructiveMigration()   // ✅ ADD THIS LINE
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}