package com.amrisha.note_room.data.repository

import com.amrisha.note_room.data.local.Note
import com.amrisha.note_room.data.local.Note_Dao

class NoteRepository(private val dao: Note_Dao) {

    fun addNote(note: Note) = dao.insert(note)

}