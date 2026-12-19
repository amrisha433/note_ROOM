package com.amrisha.note_room.ui.screens.readNoteScreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.*
import androidx.compose.material.icons.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.amrisha.note_room.data.local.Note
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadNoteScreen(note: Note,
                   onBack: () -> Unit,
                   onEdit: (Note) -> Unit) {
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm a", Locale.getDefault())
    Scaffold(topBar = {
        TopAppBar(
            title = {
                Text(text = note.title) },
            navigationIcon = {
                IconButton(onClick = {
                    onBack()
                }) {
                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                }
            }
        )
    }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)
            .padding(16.dp)
            .fillMaxSize().verticalScroll(rememberScrollState())
        ) {
            Text("Created: ${sdf.format(Date(note.timestamp))}",
                style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(24.dp))
            Text(text = note.content,
                style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,){
                Button(onClick = { onEdit(note) }) {
                    Text(text = "Edit")
                }
                Button(onClick = { /*TODO*/ },
                    colors = ButtonDefaults.buttonColors(Color.Red)) {
                    Text(text = "Delete")
                }
            }

        }
    }
    
}