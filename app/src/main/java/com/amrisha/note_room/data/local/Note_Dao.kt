package com.amrisha.note_room.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy

@Dao
interface Note_Dao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(note: Note) //to add new note

}