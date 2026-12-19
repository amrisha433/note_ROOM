package com.amrisha.note_room.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface Note_Dao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: Note) //to add new note

    @Query("SELECT * FROM notes ORDER BY id DESC")
    fun getAllNotes() : Flow<List<Note>> //to get all notes

    @Update
    suspend fun update(note: Note) //to update note

    @Delete
    suspend fun delete(note: Note) //to delete note
}