package com.example.notesapp.dao

import androidx.room.*
import com.example.notesapp.entities.Note


@Dao
interface NoteDao {
    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT * FROM notes")
    suspend fun getAllNotes(): List<Note>

    @Delete
    suspend fun delete(note: Note)

    @Update
    suspend fun update(note: Note)

    @Query("DELETE FROM notes")
    suspend fun deleteAll()
}
