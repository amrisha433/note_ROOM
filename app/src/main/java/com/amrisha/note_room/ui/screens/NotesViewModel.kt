package com.amrisha.note_room.ui.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amrisha.note_room.data.local.Note
import com.amrisha.note_room.data.repository.NoteRepository
import kotlinx.coroutines.launch

class NotesViewModel(private val repository: NoteRepository): ViewModel(){

    fun addNote(title: String, content: String)= viewModelScope.launch {
        repository.addNote(Note(0, title, content))
    }

}