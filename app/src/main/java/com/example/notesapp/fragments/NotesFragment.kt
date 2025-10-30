package com.example.notesapp.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.example.notesapp.R
import androidx.room.Room
import com.example.notesapp.database.AppDatabase
import androidx.lifecycle.lifecycleScope
import com.example.notesapp.entities.Note
import kotlinx.coroutines.launch
import android.widget.TextView





class NotesFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {

        return inflater.inflate(R.layout.fragment_notes, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadNotes()
    }
    override fun onResume() {
        super.onResume()
        loadNotes()
    }


    fun loadNotes() {
        val db = Room.databaseBuilder(
            requireContext().applicationContext,
            AppDatabase::class.java,
            "notes.db"
        ).build()

        val noteDao = db.noteDao()

        val notesContainer = view?.findViewById<LinearLayout>(R.id.notesContainer)

        viewLifecycleOwner.lifecycleScope.launch {
            val notes = noteDao.getAllNotes()

            notesContainer?.removeAllViews()

            for (note in notes) {
                val cardView = LayoutInflater.from(requireContext())
                    .inflate(R.layout.item_note, notesContainer, false)

                val titleTextView = cardView.findViewById<TextView>(R.id.noteTitle)
                val contentTextView = cardView.findViewById<TextView>(R.id.noteContent)

                titleTextView.text = note.title
                contentTextView.text = note.content


                cardView.setOnClickListener {

                   val intent= Intent(requireContext(), NoteActivity::class.java).apply {
                       putExtra("title",note.title)
                       putExtra("content",note.content)
                       putExtra("id",note.id)
                   }
                    startActivity(intent)
                }
                cardView.setOnLongClickListener {
                    androidx.appcompat.app.AlertDialog.Builder(requireContext())
                        .setTitle("Delete Note")
                        .setMessage("Do you want to delete '${note.title}'?")
                        .setPositiveButton("Delete") { _, _ ->

                            lifecycleScope.launch {
                                db.noteDao().delete(note)
                                loadNotes()
                            }
                        }
                        .setNegativeButton("Cancel", null)
                        .show()
                    true
                }



                notesContainer?.addView(cardView)
            }
        }
    }


}

