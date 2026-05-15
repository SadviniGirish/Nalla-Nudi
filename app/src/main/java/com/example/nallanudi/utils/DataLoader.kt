package com.example.nallanudi.utils

import android.content.Context
import com.example.nallanudi.dao.WordDao
import com.example.nallanudi.data.Word
import com.google.gson.Gson
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

object DataLoader {

    fun load(context: Context, dao: WordDao) {
        CoroutineScope(Dispatchers.IO).launch {

            val existing = dao.search("%")   // check if data exists

            if (existing.isEmpty()) {
                val json = context.assets.open("words.json")
                    .bufferedReader().use { it.readText() }

                val list = Gson().fromJson(json, Array<Word>::class.java).toList()

                dao.insertAll(list)
            }
        }
    }
}