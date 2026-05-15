package com.example.nallanudi.data
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "words")
data class Word(
    @PrimaryKey val id: Int,
    val english: String,
    val kannada: String,
    val explanation: String,
    val subject: String
)