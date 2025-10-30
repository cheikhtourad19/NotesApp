package com.example.notesapp

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.notesapp.entities.User
import com.google.android.material.snackbar.Snackbar

val SHARED_PREF="UserData"
val LOGGED="logged"
val EMAIL="email"
val PASSWORD="password"

class ShraedPref : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_shraed_pref)

        val connect_Button = findViewById<Button>(R.id.connectButton)
        val user=loadUser()
        findViewById<EditText>(R.id.email_et).setText(user.username);



        connect_Button.setOnClickListener {

            val email = findViewById<EditText>(R.id.email_et).text.toString()
            val password = findViewById<EditText>(R.id.password_et).text.toString()

            if(connect(email,password)){
                   intent= Intent(this, MainActivity::class.java)
                startActivity(intent)
            }else{
                findViewById<TextView>(R.id.error_tv).setText("veiller entrer des donnee valide")
            }
        }

    }


    fun connect(email:String,password:String) : Boolean{
        val sp= getSharedPreferences(SHARED_PREF,MODE_PRIVATE)
        val editor = sp.edit()

        val isLogged= sp.getBoolean(LOGGED,false)
        if(isLogged){
            Log.i("if","if is logged")
            val user=loadUser()
            if(user.username==email && user.password==password){
                Log.i("if2","if correct")
                return true;
            }else{
                Log.i("else2","else incorrect")
                return false;
            }
        }
        else{
            Log.i("else","else called")
            createUser(email,password)
            return true;
        }

    }

    fun loadUser(): User{
        val sp= getSharedPreferences(SHARED_PREF,MODE_PRIVATE)
        val email=sp.getString(EMAIL,"")
        val password=sp.getString(PASSWORD,"")
        val user=User(email!!,password!!)
        return user;
    }


    fun createUser(username:String,password:String){
        val sp= getSharedPreferences(SHARED_PREF,MODE_PRIVATE)
        val editor = sp.edit()
        editor.putString(EMAIL,username)
        editor.putString(PASSWORD,password)
        editor.putBoolean(LOGGED,true)
        editor.apply()
    }
}