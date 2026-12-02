package com.example.usandosqlite

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.cursoradapter.widget.SimpleCursorAdapter
import com.example.usandosqlite.adapter.ElementoListaAdapter
import com.example.usandosqlite.database.DatabaseHandler
import com.example.usandosqlite.databinding.ActivityListarBinding
import com.example.usandosqlite.entity.Cadastro

// class -> Define a classe da tela de listagem herdando de AppCompatActivity
class ListarActivity : AppCompatActivity() {

    // lateinit -> Garante que o binding será inicializado antes do uso (evita nulos)
    private lateinit var binding: ActivityListarBinding

    // Instância do manipulador do banco de dados para buscar os registros salvos
    private lateinit var banco: DatabaseHandler

    // onCreate -> Método do ciclo de vida chamado quando a activity é criada
    override fun onCreate(savedInstanceState: Bundle?) {
        // super.onCreate -> Executa o comportamento padrão da superclasse
        super.onCreate(savedInstanceState)

        // enableEdgeToEdge -> Ativa o design de ponta a ponta na tela
        enableEdgeToEdge()

        // ActivityListarBinding.inflate -> Prepara o layout XML usando ViewBinding
        binding = ActivityListarBinding.inflate(layoutInflater)

        // setContentView -> Exibe a interface inflada na tela
        setContentView(binding.root)

        // ViewCompat.setOnApplyWindowInsetsListener -> Gerencia as margens das barras do sistema
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // DatabaseHandler.getInstance -> Obtém a instância Singleton do banco de dados
        banco = DatabaseHandler.getInstance(this)

        binding.fabIncluir.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // Configura o ouvinte de digitação para a SearchView
        binding.svPesquisa.setOnQueryTextListener(object : android.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            // A cada caractere digitado ou apagado, o método abaixo é acionado
            override fun onQueryTextChange(newText: String?): Boolean {
                val textoBusca = newText ?: ""
                
                // Faz a pesquisa no banco de dados passando o termo de busca atual
                val registrosFiltrados = banco.search(textoBusca)
                
                // Cria um novo adapter com a lista filtrada e substitui no ListView
                val adapter = ElementoListaAdapter(this@ListarActivity, registrosFiltrados)
                binding.lvCadastro.adapter = adapter
                
                return true
            }
        })

        // Chama a função para carregar e exibir a lista inicial de registros
        montarListaIncial()
    }

    // Função privada responsável por buscar os dados no banco e conectá-los ao ListView via Adapter
    private fun montarListaIncial() {
        // val -> Declara uma variável imutável. Busca todos os cadastros salvos no banco em forma de lista mutável
        val registros: MutableList<Cadastro> = banco.listar()

        // Cria uma instância do Adapter personalizado (ElementoListaAdapter) passando o contexto e a lista
        val adapter = ElementoListaAdapter(this, registros)

        // Atribui o adapter ao componente ListView da tela para renderizar os itens customizados
        binding.lvCadastro.adapter = adapter
    }
}
