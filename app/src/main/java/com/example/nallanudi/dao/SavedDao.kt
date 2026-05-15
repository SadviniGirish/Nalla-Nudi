package com.example.nallanudi.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.nallanudi.data.SavedWord
import com.example.nallanudi.data.Word

@Dao
interface SavedDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(word: SavedWord)

    @Query("SELECT * FROM words WHERE id IN (SELECT id FROM saved_words)")
    suspend fun getSaved(): List<Word>
}