package com.example.notesapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.notesapp.R
import  android.widget.EditText
import android.widget.Button
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.notesapp.database.AppDatabase
import com.example.notesapp.entities.Note
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

// Définition de la classe SettingsFragment qui étend Fragment
class AddNoteFragment : Fragment() {

    override fun onCreateView( inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_add_note, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val titleEditText = view.findViewById<EditText>(R.id.etTitle)
        val contentEditText = view.findViewById<EditText>(R.id.etContent)
        val saveButton = view.findViewById<Button>(R.id.saveButton)

        saveButton.setOnClickListener {
            val title = titleEditText.text.toString()
            val content = contentEditText.text.toString()
            createNote(title, content)
            titleEditText.text.clear()
            contentEditText.text.clear()
        }



    }

    fun createNote(title: String, content: String){
        val db= Room.databaseBuilder(
            requireContext().applicationContext,
            AppDatabase::class.java,
            "notes.db"
        ).build()

        viewLifecycleOwner.lifecycleScope.launch {
            db.noteDao().insert(Note(title = title, content = content))
            Snackbar.make(this@AddNoteFragment.requireView(),"note created",Snackbar.LENGTH_SHORT).show()
        }
    }
}
