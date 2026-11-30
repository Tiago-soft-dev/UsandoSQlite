package com.example.usandosqlite

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.cursoradapter.widget.SimpleCursorAdapter
import com.example.usandosqlite.database.DatabaseHandler
import com.example.usandosqlite.databinding.ActivityListarBinding

class ListarActivity : AppCompatActivity() {
    private lateinit var binding: ActivityListarBinding

    private lateinit var banco: DatabaseHandler //instanciando o banco

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityListarBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        banco = DatabaseHandler.getInstance(this)


        montarListaIncial()
    }

    private fun montarListaIncial() {
        val registros = banco.listarCursor()
        val adapter= SimpleCursorAdapter(
            this,
            android.R.layout.simple_list_item_2,
            registros,
            arrayOf( "nome", "telefone"),
            intArrayOf(android.R.id.text1, android.R.id.text2),
//            arrayOf("telefone"),
//            intArrayOf(android.R.id.text1),
            0

        )
        binding.lvCadastro.adapter = adapter
    }
}