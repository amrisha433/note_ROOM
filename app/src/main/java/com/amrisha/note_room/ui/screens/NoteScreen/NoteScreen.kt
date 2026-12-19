package com.amrisha.note_room.ui.screens.NoteScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amrisha.note_room.data.local.Note
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.sp

@Composable
fun NoteScreen(
    viewModel: NotesViewModel,
    onOpenNote: (Note) -> Unit,
    editingNote: Note? = null,
    onDoneEditing: () -> Unit
) {
    val notes by viewModel.notes.collectAsState()

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var currentEditing by remember { mutableStateOf<Note?>(null) }

    LaunchedEffect(editingNote) {
        if (editingNote != null) {
            currentEditing = editingNote
            title = editingNote.title
            content = editingNote.content
            onDoneEditing()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FC))
            .padding(horizontal = 20.dp)
    ) {

        Spacer(modifier = Modifier.height(24.dp))

        // Header
        Text(
            text = "My Notes",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF1F2937)
        )

        Text(
            text = "Capture your thoughts and ideas",
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFF6B7280)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Add / Edit Note Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            ),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 3.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp)
            ) {

                Text(
                    text = if (currentEditing == null)
                        "Create a new note"
                    else
                        "Edit note",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF374151)
                )

                Spacer(modifier = Modifier.height(14.dp))

                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    placeholder = {
                        Text("Note title")
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedTextField(
                    value = content,
                    onValueChange = { content = it },
                    placeholder = {
                        Text("Write your note here...")
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp),
                    shape = RoundedCornerShape(14.dp),
                    maxLines = 5
                )

                Spacer(modifier = Modifier.height(14.dp))

                Button(
                    onClick = {

                        if (title.isNotBlank() && content.isNotBlank()) {

                            if (currentEditing == null) {

                                viewModel.addNote(
                                    title.trim(),
                                    content.trim()
                                )

                            } else {

                                viewModel.updateNote(
                                    currentEditing!!.copy(
                                        title = title.trim(),
                                        content = content.trim()
                                    )
                                )

                                currentEditing = null
                            }

                            title = ""
                            content = ""
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {

                    Text(
                        text = if (currentEditing == null)
                            "Add Note"
                        else
                            "Update Note",
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Notes section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = "Your Notes",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1F2937)
            )

            Text(
                text = "${notes.size} notes",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF6B7280)
            )
        }

        Spacer(modifier = Modifier.height(14.dp))

        if (notes.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 40.dp),
                contentAlignment = Alignment.Center
            ) {

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "📝",
                        fontSize = 45.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "No notes yet",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Text(
                        text = "Create your first note above",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Gray
                    )
                }
            }

        } else {

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {

                items(
                    items = notes,
                    key = { it.id }
                ) { note ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onOpenNote(note)
                            },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = Color(note.color)
                        ),
                        elevation = CardDefaults.cardElevation(
                            defaultElevation = 2.dp
                        )
                    ) {

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(18.dp)
                        ) {

                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF27272A)
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(
                                text = note.content,
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF52525B),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Text(
                                text = "Tap to view",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF71717A)
                            )
                        }
                    }
                }
            }
        }
    }
}

//@Composable
//fun NoteScreen(viewModel: NotesViewModel,
//               onOpenNote: (Note) -> Unit,
//               editingNote: Note? = null,
//               onDoneEditing: () -> Unit) {
//
//    //get note at real time from db
//    val notes by viewModel.notes.collectAsState()
//
//    var title by remember { mutableStateOf("") }
//    var content by remember { mutableStateOf("") }
//    var currentEditing by remember { mutableStateOf<Note?>(null) }
//
//
//    LaunchedEffect(editingNote) {
//        if (editingNote != null) {
//            currentEditing = editingNote
//            title = editingNote.title
//            content = editingNote.content
//            onDoneEditing() // Reset editing state
//        }
//    }
//
//    Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
//        Text(text = if (currentEditing == null) "Add Note" else "Update Note",
//            style = MaterialTheme.typography.titleLarge
//        )
//        Spacer(modifier = Modifier.height(12.dp))
//        OutlinedTextField(
//            value = title,
//            onValueChange = { title = it},
//            placeholder = { Text("Title")},
//            modifier = Modifier.fillMaxWidth(),
//            singleLine = true
//        )
//        Spacer(modifier = Modifier.height(12.dp))
//        OutlinedTextField(
//            value = content,
//            onValueChange = { content = it},
//            placeholder = { Text("Content")},
//            modifier = Modifier.fillMaxWidth().height(100.dp),
//            maxLines = 3,
//        )
//        Spacer(modifier = Modifier.height(10.dp))
//
//        Button(
//            onClick = {
//                if(title.isNotEmpty() && content.isNotEmpty()){
//                    if (currentEditing == null){
//                        viewModel.addNote(title, content)
//                    }else{
//                        viewModel.updateNote(currentEditing!!.copy(
//                            title = title, content = content
//                        ))
//                        currentEditing = null
//                    }
//                    title = ""
//                    content = ""
//                }else{
//
//                }
//            },
//            modifier = Modifier.fillMaxWidth(),
//
//        ){
//            Text(text = if (currentEditing == null) "Add Note" else "Update Note",
//                //style = MaterialTheme.typography.titleLarge
//            )
//        }
//        Spacer(modifier = Modifier.height(12.dp))
//
//        Text(text = "My Notes",
//            style = MaterialTheme.typography.titleLarge)
//
//        Spacer(modifier = Modifier.height(12.dp))
//
//        LazyColumn(verticalArrangement = Arrangement.spacedBy(11.dp)){
//            items(notes){ note ->
//            Surface(modifier = Modifier.fillMaxWidth()
//                .clickable { onOpenNote(note) },
//                color = Color(note.color),
//                shape = RoundedCornerShape(14.dp)
//            ) {
//                Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
//                    Text(text = note.title,
//                        style = MaterialTheme.typography.titleLarge
//                    )
//                    Spacer(modifier = Modifier.height(12.dp))
//                    Text(text = note.content.take(20)+ if (note.content.length > 20) "..." else "",
//                        style = MaterialTheme.typography.bodySmall)
//                }
//
//            }
//            }
//        }
//
//    }
//}

//
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//private fun NoteScreenPreview() {
//    NoteScreen()
//}