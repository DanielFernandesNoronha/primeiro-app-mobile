package com.example.projetoum

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val nomeUsuario = findViewById<EditText>(R.id.placeName)
        val nomeSenha = findViewById<EditText>(R.id.placeSenha)
        val botaoEntrar = findViewById<Button>(R.id.buttonEntrar)

        botaoEntrar.setOnClickListener {

            val nome = nomeUsuario.text.toString()
            val senha = nomeSenha.text.toString()

            val preferencia = getSharedPreferences("DB", MODE_PRIVATE)
            val editarDB = preferencia.edit()
            editarDB.putString("NOME", nome)
            editarDB.putString("SENHA", senha)
            editarDB.apply()

            val intencao = Intent(this, teladeacao::class.java)
            startActivity(intencao)

        }
    }
}