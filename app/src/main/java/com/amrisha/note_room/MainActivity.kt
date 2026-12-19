package com.amrisha.note_room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amrisha.note_room.data.local.Note
import com.amrisha.note_room.data.local.NoteDatabase
import com.amrisha.note_room.data.repository.NoteRepository
import com.amrisha.note_room.ui.screens.NoteScreen.NoteScreen
import com.amrisha.note_room.ui.screens.NoteScreen.NotesViewModel
import com.amrisha.note_room.ui.screens.readNoteScreen.ReadNoteScreen
import com.amrisha.note_room.ui.theme.Note_ROOMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            Note_ROOMTheme {
                val db = NoteDatabase.getDatabase(this)
                val repository = NoteRepository(db.noteDao())
                val factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        return NotesViewModel(repository) as T
                    }
                }
                val viewModel : NotesViewModel = viewModel(factory = factory )
                var selectedNote by remember { mutableStateOf<Note?>(null) }
                var editingNote by remember { mutableStateOf<Note?>(null) }
                if(selectedNote == null){
                    NoteScreen(
                        viewModel= viewModel,
                        onOpenNote = {note -> selectedNote = note},
                        editingNote = editingNote,
                        onDoneEditing = {editingNote = null})
                }else{
                    ReadNoteScreen(note = selectedNote!!,
                        onBack = {selectedNote = null},
                        onEdit = { note ->
                            editingNote = note
                            selectedNote = null
                        },
                        onDelete = {
                            viewModel.deleteNote(selectedNote!!)
                            selectedNote = null
                        }
                        )
                }

            }
        }
    }
}
