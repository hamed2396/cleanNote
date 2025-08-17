package com.example.cleannote.feature_note.domain.use_case

import com.example.cleannote.feature_note.domain.repository.NoteRepository
import javax.inject.Inject

class GetNotesUseCase @Inject constructor(private val repository: NoteRepository) {

    operator fun invoke()  {

    }

}