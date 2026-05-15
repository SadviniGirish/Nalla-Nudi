package com.example.nallanudi.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.nallanudi.data.Word
import com.example.nallanudi.database.AppDatabase
import com.example.nallanudi.repository.WordRepository
import kotlinx.coroutines.launch

class MainViewModel(app: Application) : AndroidViewModel(app) {

    private val repo: WordRepository

    val words = MutableLiveData<List<Word>>()
    val savedWords = MutableLiveData<List<Word>>()   // ✅ only once

    init {
        val db = AppDatabase.getDatabase(app)
        repo = WordRepository(db.wordDao(), db.savedDao())   // ✅ FIXED
    }

    fun search(query: String) {
        viewModelScope.launch {
            words.postValue(repo.search(query))
        }
    }

    fun loadSaved() {
        viewModelScope.launch {
            savedWords.postValue(repo.getSaved())
        }
    }

    fun save(word: Word) {
        viewModelScope.launch {
            repo.save(word)
        }
    }
}