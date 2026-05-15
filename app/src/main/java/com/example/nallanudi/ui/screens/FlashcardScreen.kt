package com.example.nallanudi.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nallanudi.data.Word

@Composable
fun FlashcardScreen(words: List<Word>) {

    var index by remember { mutableStateOf(0) }
    var flipped by remember { mutableStateOf(false) }

    if (words.isEmpty()) {
        Text("No saved words")
        return
    }

    val word = words[index]

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Flashcards", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .clickable { flipped = !flipped }
        ) {
            Box(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                Text(
                    text = if (flipped) word.kannada else word.english,
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            index = (index + 1) % words.size
            flipped = false
        }) {
            Text("Next")
        }
    }
}