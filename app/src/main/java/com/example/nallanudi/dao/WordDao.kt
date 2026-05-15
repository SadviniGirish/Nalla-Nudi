package com.example.nallanudi.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.nallanudi.data.Word
import androidx.room.OnConflictStrategy
@Dao
interface WordDao {

    @Query("SELECT * FROM words WHERE english LIKE :query LIMIT 20")
    suspend fun search(query: String): List<Word>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<Word>)
}