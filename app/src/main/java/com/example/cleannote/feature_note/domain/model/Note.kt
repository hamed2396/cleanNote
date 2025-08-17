package com.example.cleannote.feature_note.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cleannote.feature_note.presentation.ui.theme.BabyBlue
import com.example.cleannote.feature_note.presentation.ui.theme.LightGreen
import com.example.cleannote.feature_note.presentation.ui.theme.RedOrange
import com.example.cleannote.feature_note.presentation.ui.theme.RedPink
import com.example.cleannote.feature_note.presentation.ui.theme.Violet

@Entity(tableName = "note")
data class Note(
    val title: String,
    val content: String,
    val timestamp: Long,
    val color: Int,
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null
) {
    companion object {
        val noteColors = listOf(RedOrange, LightGreen, Violet, BabyBlue, RedPink)
    }
}
