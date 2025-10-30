package com.example.notesapp.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.example.notesapp.R
import androidx.appcompat.widget.SwitchCompat
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.notesapp.database.AppDatabase
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

// Définition de la classe SettingsFragment qui étend Fragment
class SettingsFragment : Fragment() {

    override fun onCreateView( inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_settings, container, false)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnClearData).setOnClickListener {

            AlertDialog.Builder(requireContext())
                .setTitle("Effacer toutes les données")
                .setMessage("Êtes-vous sûr de vouloir supprimer toutes les notes?")
                .setPositiveButton("Effacer") { _, _ ->
                    deletnotes();
                    Snackbar.make(this@SettingsFragment.requireView(),"notes effacées",Snackbar.LENGTH_SHORT).show()
                }
                .setNegativeButton("Annuler", null)
                .show()
        }

        view.findViewById<SwitchCompat>(R.id.switchDarkMode).setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                Snackbar.make(this@SettingsFragment.requireView(),"mode sombre activé",Snackbar.LENGTH_SHORT).show()
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                Snackbar.make(this@SettingsFragment.requireView(),"mode sombre désactivé",Snackbar.LENGTH_SHORT).show()
            }
        }
    }

    fun deletnotes(){
        val db= Room.databaseBuilder(
            requireContext().applicationContext,
            AppDatabase::class.java,
            "notes.db"
        ).build()

        viewLifecycleOwner.lifecycleScope.launch {
            db.noteDao().deleteAll()

        }
    }
}
