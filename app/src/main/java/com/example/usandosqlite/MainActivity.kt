package com.example.usandosqlite

import android.content.ContentValues
import android.content.Intent
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.usandosqlite.database.DatabaseHandler
import com.example.usandosqlite.databinding.ActivityMainBinding
import com.example.usandosqlite.entity.Cadastro

// class -> Define uma nova classe em Kotlin
// AppCompatActivity -> Classe base do Android para criar telas compatíveis com recursos modernos
class MainActivity : AppCompatActivity() {

    // private -> Restringe o acesso a esta variável apenas dentro desta classe
    // lateinit -> Informa ao Kotlin que a variável não será inicializada agora, mas o será antes de ser usada (evita nulos)
    // var -> Declara uma variável mutável (cujo valor pode ser alterado)
    private lateinit var binding: ActivityMainBinding

    private lateinit var banco: DatabaseHandler

    // override -> Indica que estamos sobrescrevendo um método que pertence à classe pai (AppCompatActivity)
    // onCreate -> Ciclo de vida inicial executado quando a Activity é criada
    override fun onCreate(savedInstanceState: Bundle?) {
        // super.onCreate -> Chama a implementação original do ciclo de vida na classe pai
        super.onCreate(savedInstanceState)

        // ActivityMainBinding.inflate -> Constrói/infla o layout XML baseado no padrão ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)

        // enableEdgeToEdge -> Ativa o modo de tela inteira (atrás das barras de status e navegação)
        enableEdgeToEdge()

        // setContentView -> Define a raiz do layout inflado (binding.root) como a tela principal da Activity
        setContentView(binding.root)

        // ViewCompat.setOnApplyWindowInsetsListener -> Ouve as margens das barras do sistema para ajustar o padding dinamicamente
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // DatabaseHandler.getInstance -> Obtém a instância única (Singleton) do gerenciador do banco de dados
        banco = DatabaseHandler.getInstance(this)

        binding.etCod.setText(intent.getIntExtra("cod", 0).toString())
        binding.etNome.setText(intent.getStringExtra("nome"))
        binding.etTelefone.setText(intent.getStringExtra("telefone"))

        // setOnClickListener -> Adiciona um ouvinte de cliques ao botão de inclusão
//        binding.btIncluir.setOnClickListener {
//            btIncluirOnClick()
//        }

        // setOnClickListener -> Adiciona um ouvinte de cliques ao botão de alteração
        binding.btAlterar.setOnClickListener {
            btAlterarOnClick()
        }

        // setOnClickListener -> Adiciona um ouvinte de cliques ao botão de exclusão
        binding.btExcluir.setOnClickListener {
            btExcluirOnClick()
        }

        // setOnClickListener -> Adiciona um ouvinte de cliques ao botão de pesquisa
        binding.btPesquisar.setOnClickListener {
            btPesquisarOnClick()
        }

        // setOnClickListener -> Adiciona um ouvinte de cliques ao botão de listagem
//        binding.btListar.setOnClickListener {
//            btListarOnClick()
//        }
    }

    // Função personalizada chamada ao clicar no botão de incluir
    fun btIncluirOnClick() {
        // Cria um objeto do tipo Cadastro preenchendo com os textos digitados nos EditTexts
        val cadastro = Cadastro(
            id = 0,
            nome = binding.etNome.text.toString(),
            telefone = binding.etTelefone.text.toString()
        )

        // Chama o método inserir do banco de dados passando o objeto
        banco.inserir(cadastro)

        // Toast.makeText -> Exibe uma mensagem flutuante rápida (feedback visual de sucesso)
        Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
    }

    // Função personalizada chamada ao clicar no botão de alterar
    fun btAlterarOnClick() {
        // Cria um objeto Cadastro recuperando o ID digitado e convertendo para inteiro (.toInt())
        val cadastro = Cadastro(
            id = binding.etCod.text.toString().toInt(),
            nome = binding.etNome.text.toString(),
            telefone = binding.etTelefone.text.toString()
        )

        // Chama o método alterar do banco de dados
        banco.alterar(cadastro)

        Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()

        val intent = Intent(this, ListarActivity::class.java)
        startActivity(intent)
//        finish()
    }

    // Função personalizada chamada ao clicar no botão de excluir
    fun btExcluirOnClick() {
        // Armazena em uma constante (val) o texto digitado no campo de código
        val codStr = binding.etCod.text.toString()

        // isNotEmpty() -> Verifica se a string não está em branco para evitar erros de conversão
        if (codStr.isNotEmpty()) {
            // Converte a string para Int (.toInt()) e executa a exclusão no banco
            banco.excluir(codStr.toInt())

            Toast.makeText(this, "Sucesso", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Informe o código", Toast.LENGTH_SHORT).show()
        }
    }

    // Função personalizada chamada ao clicar no botão de pesquisar
    fun btPesquisarOnClick() {

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Digite o código para pesquisar")
        val etCodPesquisa = EditText(this)
        builder.setView(etCodPesquisa)
        builder.setCancelable(false)
        builder.setNegativeButton("fechar", null)
        builder.setPositiveButton("Pesquisar", { dialog, which ->
            // Realiza a pesquisa no banco buscando pelo ID convertido para inteiro
            val cadastro = banco.pesquisar(etCodPesquisa.text.toString().toInt())

            // if/else -> Estrutura condicional para verificar se o objeto retornado não é nulo
            if (cadastro != null) {
                // Preenche os campos de texto da tela com os dados encontrados no banco
                binding.etCod.setText(etCodPesquisa.text.toString())
                binding.etNome.setText(cadastro.nome)
                binding.etTelefone.setText(cadastro.telefone)
            } else {
                Toast.makeText(this, "Registro não encontrado", Toast.LENGTH_SHORT).show()
            }
        })
        builder.show()

    }

    // Função personalizada chamada ao clicar no botão de listar
    fun btListarOnClick() {
        // Intent -> Objeto usado para realizar uma transição entre Activities (neste caso, abrindo a ListarActivity)
        val intent = Intent(this, ListarActivity::class.java)

        // startActivity -> Inicia a nova Activity configurada na Intent
        startActivity(intent)
    }

    // companion object -> Cria membros estáticos (compartilhados pela classe, sem precisar instanciá-la)
    companion object {
        private const val ID = 0
        private const val NOME = 1
        private const val TELEFONE = 2
    }
}
