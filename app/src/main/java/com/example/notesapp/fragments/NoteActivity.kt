package com.example.notesapp.fragments

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.room.Room

import com.example.notesapp.R
import com.example.notesapp.database.AppDatabase
import com.example.notesapp.entities.Note
import kotlinx.coroutines.launch

class NoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val intent=getIntent()
        val title=intent.getStringExtra("title")
        val content=intent.getStringExtra("content")
        val id=intent.getIntExtra("id",0)
        setContentView(R.layout.activity_note)
        val titleTextView = findViewById<TextView>(R.id.etTitle)
        val contentTextView = findViewById<TextView>(R.id.etContent)
        titleTextView.text = title
        contentTextView.text = content
        val quitButton = findViewById<Button>(R.id.quitButton)
        quitButton.setOnClickListener {
            finish()
        }
        val saveButton = findViewById<Button>(R.id.saveButton)
        saveButton.setOnClickListener {
            updateNote(id, titleTextView.text.toString(), contentTextView.text.toString())
            finish()
        }
        val deleteButton = findViewById<Button>(R.id.deleteButton)
        deleteButton.setOnClickListener {
            deleteNote(id)
            finish()

        }

    }

    fun deleteNote(id: Int) {
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "notes.db"
        ).build()

        lifecycleScope.launch {
            db.noteDao().delete(Note(id, "", ""))
        }
    }

    private fun updateNote(id: Int, title: String, content: String) {
        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "notes.db"
        ).build()

        lifecycleScope.launch {
            db.noteDao().update(Note(id, title, content))
        }
    }


}