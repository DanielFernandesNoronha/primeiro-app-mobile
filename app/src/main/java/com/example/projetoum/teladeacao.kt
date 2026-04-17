package com.example.projetoum

import android.os.Bundle
import android.text.Editable
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class teladeacao : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_teladeacao)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val botao_voltar = findViewById<Button>(R.id.botao_voltar)
        val resposta = findViewById<TextView>(R.id.resposta)
        val sortear = findViewById<Button>(R.id.buttonRandominze)

        val preferencia = getSharedPreferences("DB", MODE_PRIVATE)
        val nome_usuario = preferencia.getString("NOME", "Sem nome")

        val mensagemBoasVindas = findViewById<TextView>(R.id.text02)
        mensagemBoasVindas.text = "Olá $nome_usuario, vamos sortear o que você vai comer hoje?!"

        botao_voltar.setOnClickListener {
            finish()
        }

        val listaComidas = listOf(
            "Pizza",
            "Sorvete",
            "Hambúrguer",
            "Sushi",
            "Açaí",
            "Pastel",
            "Esfiha",
            "Hot Dog",
            "Cozinhar em casa"
        )

        sortear.setOnClickListener {
            val resultado = listaComidas.random()
            resposta.text = resultado.toString()
        }


    }
}