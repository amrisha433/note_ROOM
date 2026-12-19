package com.amrisha.note_room.data.repository

import com.amrisha.note_room.data.local.Note
import com.amrisha.note_room.data.local.Note_Dao
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dao: Note_Dao) {

    fun getNotes() : Flow<List<Note>> = dao.getAllNotes()
    suspend fun addNote(note: Note) = dao.insert(note)
    suspend fun updateNote(note: Note) = dao.update(note)
    suspend fun deleteNote(note: Note) = dao.delete(note)


}