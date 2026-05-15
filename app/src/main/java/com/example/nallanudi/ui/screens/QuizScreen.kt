package com.example.nallanudi.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.nallanudi.data.Word

@Composable
fun QuizScreen(words: List<Word>) {

    if (words.size < 4) {
        Text("Not enough words for quiz")
        return
    }

    var index by remember { mutableStateOf(0) }
    var score by remember { mutableStateOf(0) }
    var options by remember { mutableStateOf(listOf<Word>()) }
    var selected by remember { mutableStateOf<Word?>(null) }
    var answered by remember { mutableStateOf(false) }

    val currentWord = words[index]

    // Generate options
    LaunchedEffect(index) {
        val wrongOptions = words.filter { it.id != currentWord.id }
            .shuffled()
            .take(3)
            .toMutableList()

        wrongOptions.add(currentWord)
        options = wrongOptions.shuffled()

        selected = null
        answered = false   // ✅ RESET HERE
    }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Quiz Mode 🎯", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(16.dp))

        Text("What is the meaning of:")
        Text(currentWord.english, style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        options.forEach { option ->
            Button(
                onClick = {
                    if (!answered) {
                        selected = option
                        answered = true

                        if (option.id == currentWord.id) {
                            score++
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(option.kannada)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            index = (index + 1) % words.size
        }) {
            Text("Next")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text("Score: $score")
    }
}