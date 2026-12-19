package com.amrisha.note_room.ui.screens.NoteScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amrisha.note_room.data.local.Note
import com.amrisha.note_room.ui.screens.NoteScreen.NotesViewModel

@Composable
fun NoteScreen(viewModel: NotesViewModel,
               onOpenNote: (Note) -> Unit,
               editingNote: Note? = null,
               onDoneEditing: () -> Unit) {

    //get note at real time from db
    val notes by viewModel.notes.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var currentEditing by remember { mutableStateOf<Note?>(null) }


    LaunchedEffect(editingNote) {
        if (editingNote != null) {
            currentEditing = editingNote
            title = editingNote.title
            content = editingNote.content
            onDoneEditing() // Reset editing state
        } else {
            title = ""
            content = ""
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
        Text(text = if (currentEditing == null) "Add Note" else "Update Note",
            style = MaterialTheme.typography.titleLarge
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = title,
            onValueChange = { title = it},
            placeholder = { Text("Title")},
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = content,
            onValueChange = { content = it},
            placeholder = { Text("Content")},
            modifier = Modifier.fillMaxWidth().height(100.dp),
            maxLines = 3,
        )
        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if(title.isNotEmpty() && content.isNotEmpty()){
                    if (currentEditing == null){
                        viewModel.addNote(title, content)
                    }else{
                        viewModel.updateNote(currentEditing!!.copy(
                            title = title, content = content
                        ))
                        currentEditing = null
                    }
                    title = ""
                    content = ""
                }else{

                }
            },
            modifier = Modifier.fillMaxWidth(),

        ){
            Text(text = if (currentEditing == null) "Add Note" else "Update Note",
                //style = MaterialTheme.typography.titleLarge
            )
        }
        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "My Notes",
            style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(11.dp)){
            items(notes){ note ->
            Surface(modifier = Modifier.fillMaxWidth()
                .clickable { onOpenNote(note) },
                color = Color(note.color),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
                    Text(text = note.title,
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = note.content,
                        style = MaterialTheme.typography.bodySmall)
                }

            }
            }
        }

    }
}

//
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//private fun NoteScreenPreview() {
//    NoteScreen()
//}