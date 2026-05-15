package com.example.nallanudi

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.nallanudi.data.Word
import com.example.nallanudi.database.AppDatabase
import com.example.nallanudi.utils.DataLoader
import com.example.nallanudi.viewmodel.MainViewModel
import com.example.nallanudi.ui.screens.FlashcardScreen
import com.example.nallanudi.ui.screens.QuizScreen
import java.util.*

class MainActivity : ComponentActivity() {

    private lateinit var tts: TextToSpeech

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val dao = AppDatabase.getDatabase(this).wordDao()
        DataLoader.load(this, dao)

        tts = TextToSpeech(this) {
            tts.language = Locale.US
        }

        setContent {
            MaterialTheme {
                MainScreen {
                    tts.speak(it, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            }
        }
    }
}

@Composable
fun MainScreen(vm: MainViewModel = viewModel(), onSpeak: (String) -> Unit = {}) {

    var query by remember { mutableStateOf("") }
    var showFlashcards by remember { mutableStateOf(false) }
    var showQuiz by remember { mutableStateOf(false) }

    val words by vm.words.observeAsState(emptyList())
    val savedWords by vm.savedWords.observeAsState(emptyList())

    // Navigation
    if (showQuiz) {
        BackHandler { showQuiz = false }
        QuizScreen(words)
        return
    }

    if (showFlashcards) {
        BackHandler { showFlashcards = false }
        FlashcardScreen(savedWords)
        return
    }

    // Gradient Background
    val gradient = Brush.verticalGradient(
        colors = listOf(
            MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
            MaterialTheme.colorScheme.background
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradient)
    ) {

        // ✅ SAFE HEADER (NO TopAppBar)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
                .padding(16.dp)
        ) {
            Text(
                text = "Nalla-Nudi 📚",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            // Search
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    vm.search(it)
                },
                placeholder = { Text("🔍 Search technical terms...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Buttons
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = {
                        vm.loadSaved()
                        showFlashcards = true
                    },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("📚")
                }

                Button(
                    onClick = { showQuiz = true },
                    modifier = Modifier.weight(1f)
                ) {
                    Text("🎯")
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Word list
            LazyColumn {
                items(words) { word ->
                    WordItem(
                        word = word,
                        onSpeak = { onSpeak(word.english) },
                        onSave = { vm.save(word) }
                    )
                }
            }
        }
    }
}

@Composable
fun WordItem(
    word: Word,
    onSpeak: () -> Unit,
    onSave: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.95f)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = word.english,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = word.kannada,
                style = MaterialTheme.typography.bodyLarge
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = word.explanation,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {

                Button(onClick = onSpeak) {
                    Text("🔊 Speak")
                }

                Button(onClick = onSave) {
                    Text("⭐ Save")
                }
            }
        }
    }
}