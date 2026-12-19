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
import androidx.compose.ui.unit.*
import com.amrisha.note_room.data.local.Note
import java.text.SimpleDateFormat
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.ui.text.font.FontWeight
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadNoteScreen(
    note: Note,
    onBack: () -> Unit,
    onEdit: (Note) -> Unit,
    onDelete: (Note) -> Unit
) {

    val sdf = SimpleDateFormat(
        "dd MMM yyyy • hh:mm a",
        Locale.getDefault()
    )

    Scaffold(
        containerColor = Color(0xFFF8F9FC),

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Note",
                        fontWeight = FontWeight.SemiBold
                    )
                },

                navigationIcon = {
                    IconButton(
                        onClick = onBack
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFF8F9FC)
                )
            )
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
        ) {

            Spacer(modifier = Modifier.height(16.dp))

            // Note Card
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color(note.color)
                ),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 3.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp)
                ) {

                    // Title
                    Text(
                        text = note.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF27272A)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Date
                    Text(
                        text = sdf.format(Date(note.timestamp)),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF71717A)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    HorizontalDivider(
                        color = Color.Black.copy(alpha = 0.08f)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Content
                    Text(
                        text = note.content,
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color(0xFF3F3F46),
                        lineHeight = 26.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Edit button
            Button(
                onClick = {
                    onEdit(note)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {

                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit"
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Edit Note",
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Delete button
            OutlinedButton(
                onClick = {
                    onDelete(note)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(
                    1.dp,
                    Color(0xFFDC2626)
                ),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = Color(0xFFDC2626)
                )
            ) {

                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Delete"
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Delete Note",
                    fontWeight = FontWeight.SemiBold
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun ReadNoteScreen(note: Note,
//                   onBack: () -> Unit,
//                   onEdit: (Note) -> Unit,
//                   onDelete: (Note) -> Unit) {
//    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm a", Locale.getDefault())
//    Scaffold(topBar = {
//        TopAppBar(
//            title = {
//                Text(text = note.title) },
//            navigationIcon = {
//                IconButton(onClick = onBack) {
//                    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
//                }
//            }
//        )
//    }
//    ) { innerPadding ->
//        Column(modifier = Modifier.padding(innerPadding)
//            .padding(16.dp)
//            .fillMaxSize().verticalScroll(rememberScrollState())
//        ) {
//            Text("Created: ${sdf.format(Date(note.timestamp))}",
//                style = MaterialTheme.typography.bodyMedium)
//            Spacer(modifier = Modifier.height(24.dp))
//            Text(text = note.content,
//                style = MaterialTheme.typography.bodySmall)
//            Spacer(modifier = Modifier.height(16.dp))
//            Row(modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceEvenly,){
//                Button(onClick = { onEdit(note) }) {
//                    Text(text = "Edit")
//                }
//                Button(onClick = { onDelete(note) },
//                    colors = ButtonDefaults.buttonColors(Color.Red)) {
//                    Text(text = "Delete")
//                }
//            }
//
//        }
//    }
//
//}