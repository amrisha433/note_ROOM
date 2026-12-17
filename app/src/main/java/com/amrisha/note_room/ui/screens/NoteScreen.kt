package com.amrisha.note_room.ui.screens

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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun NoteScreen(modifier: Modifier = Modifier) {

    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }


    Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
        Text(text = "Notes",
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
            onClick = { /*TODO*/ },
            modifier = Modifier.fillMaxWidth(),

        ){
            Text(text = "Add Note")
        }
        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "My Notes",
            style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(11.dp)){
            items(10){
            Surface(modifier = Modifier.fillMaxWidth()
                .clickable { /*TODO*/ },
                color = Color.Blue.copy(alpha = 0.6f),
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(modifier = Modifier.fillMaxSize().padding(16.dp)){
                    Text(text = "Note Screen",
                        style = MaterialTheme.typography.titleLarge
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(text = "Content from database",
                        style = MaterialTheme.typography.bodySmall)
                }

            }
            }
        }

    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun NoteScreenPreview() {
    NoteScreen()
}