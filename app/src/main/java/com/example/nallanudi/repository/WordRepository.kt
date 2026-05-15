package com.example.nallanudi.repository

import com.example.nallanudi.dao.WordDao
import com.example.nallanudi.dao.SavedDao
import com.example.nallanudi.data.SavedWord
import com.example.nallanudi.data.Word

class WordRepository(
    private val dao: WordDao,
    private val savedDao: SavedDao
) {

    suspend fun search(query: String) = dao.search("%$query%")

    suspend fun save(word: Word) {
        savedDao.save(SavedWord(word.id))
    }

    suspend fun getSaved(): List<Word> {
        return savedDao.getSaved()
    }
}