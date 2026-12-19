package com.amrisha.note_room.ui.screens.NoteScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.amrisha.note_room.data.local.Note
import com.amrisha.note_room.data.repository.NoteRepository
import com.amrisha.note_room.util.ColorUtil
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NotesViewModel(private val repository: NoteRepository): ViewModel(){

    val notes = repository.getNotes().stateIn(viewModelScope, SharingStarted.Companion.WhileSubscribed(), emptyList())

    fun addNote(title: String, content: String)= viewModelScope.launch {
        val color = ColorUtil.getRandomColor()
        repository.addNote(Note(title = title, content = content, color = color))
    }

    fun updateNote(note: Note) = viewModelScope.launch {
        repository.updateNote(note)
    }

    fun deleteNote(note: Note) = viewModelScope.launch {
        repository.deleteNote(note)
    }


}