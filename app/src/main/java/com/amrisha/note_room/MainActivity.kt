package com.amrisha.note_room

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.amrisha.note_room.data.local.NoteDatabase
import com.amrisha.note_room.data.repository.NoteRepository
import com.amrisha.note_room.ui.screens.NoteScreen
import com.amrisha.note_room.ui.screens.NotesViewModel
import com.amrisha.note_room.ui.theme.Note_ROOMTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val db = NoteDatabase.getDatabase(this)
            val repository = NoteRepository(db.noteDao())
            val factory = object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return NotesViewModel(repository) as T
                }
            }
            var viewModel : NotesViewModel = viewModel(factory = factory )
            Note_ROOMTheme {
                NoteScreen(viewModel= viewModel)
            }
        }
    }
}
