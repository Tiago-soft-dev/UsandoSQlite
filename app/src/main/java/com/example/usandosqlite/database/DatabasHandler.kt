package com.example.usandosqlite.database

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.usandosqlite.entity.Cadastro

// class -> Define a classe DatabaseHandler que herda de SQLiteOpenHelper para gerenciar o banco de dados SQLite
class DatabaseHandler(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NOME, null, DATABASE_VERSION) {

    // override -> Sobrescreve o método onCreate chamado na primeira vez que o banco é criado no dispositivo
    override fun onCreate(banco: SQLiteDatabase?) {
        // execSQL -> Executa o comando SQL para criar a tabela "cadastro" com colunas _id, nome e telefone
        banco?.execSQL(
            "CREATE TABLE IF NOT EXISTS ${TABLE_NAME}( _id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "nome TEXT, telefone TEXT ) "
        )
    }

    // override -> Sobrescreve o método onUpgrade chamado quando há mudança na versão do banco de dados
    override fun onUpgrade(
        banco: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        // Apaga a tabela antiga se ela existir e recria chamando onCreate
        banco?.execSQL("DROP TABLE IF EXISTS ${TABLE_NAME}")
        this.onCreate(banco)
    }

    // Função para inserir um novo registro no banco de dados
    fun inserir(cadastro: Cadastro) {
        // writableDatabase -> Abre o banco de dados em modo de escrita
        val banco = this.writableDatabase

        // ContentValues -> Estrutura chave-valor usada para armazenar os dados que serão gravados nas colunas
        val registro = ContentValues()
        registro.put("nome", cadastro.nome)
        registro.put("telefone", cadastro.telefone)

        // insert -> Insere os dados na tabela correspondente
        banco.insert(TABLE_NAME, null, registro)
    }

    // Função para atualizar um registro existente no banco de dados
    fun alterar(cadastro: Cadastro) {
        val banco = this.writableDatabase

        val registro = ContentValues()
        registro.put("nome", cadastro.nome)
        registro.put("telefone", cadastro.telefone)

        // update -> Atualiza os dados na tabela onde a condição _id seja igual ao ID do cadastro
        banco.update(
            TABLE_NAME,
            registro,
            "_id = ${cadastro.id}", null
        )
    }

    // Função para excluir um registro do banco de dados pelo ID
    fun excluir(id: Int) {
        val banco = this.writableDatabase

        // delete -> Remove o registro da tabela onde o _id corresponda ao ID informado
        banco.delete("cadastro", "_id =  ${id}", null)
    }

    // Função para pesquisar um cadastro específico pelo ID, retornando um objeto Cadastro ou nulo
    fun pesquisar(id: Int): Cadastro? {
        val banco = this.writableDatabase

        // query -> Realiza uma consulta SQL retornando um Cursor com os resultados
        val cursor = banco.query(
            TABLE_NAME,
            null,
            "_id = ${id}",
            null,
            null,
            null,
            null
        )

        // cursor.moveToNext -> Move para o primeiro registro encontrado
        if (cursor.moveToNext()) {
            val cadastro = Cadastro(
                cursor.getInt(ID),
                cursor.getString(NOME),
                cursor.getString(TELEFONE)
            )
            return cadastro
        } else {
            return null
        }
    }

    // Função auxiliar que retorna um Cursor bruto com todos os registros (útil para SimpleCursorAdapter)
    fun listarCursor(): Cursor {
        val banco = this.writableDatabase

        val cursor = banco.query(
            TABLE_NAME,
            null,
            null,
            null,
            null,
            null,
            null
        )
        return cursor
    }

    // Função para listar todos os registros do banco convertendo-os em uma lista mutável de objetos Cadastro
    fun listar(): MutableList<Cadastro> {
        val banco = this.writableDatabase

        val cursor = banco.query(
            TABLE_NAME,
            null,
            null,
            null,
            null,
            null,
            null
        )
        val registros : MutableList<Cadastro> = mutableListOf<Cadastro>()

        // while -> Percorre todas as linhas retornadas pelo cursor
        while(cursor.moveToNext()){
            val cadastro = Cadastro(
                cursor.getInt(ID),
                cursor.getString(NOME),
                cursor.getString(TELEFONE)
            )
            registros.add(cadastro)
        }
        return registros
    }

    // Função para pesquisar cadastros pelo nome usando a cláusula LIKE
    fun search(nome: String): MutableList<Cadastro> {
        val banco = this.readableDatabase
        
        // Realiza a consulta SQL onde a coluna 'nome' contém o texto digitado
        val cursor = banco.query(
            TABLE_NAME,
            null,
            "nome LIKE ?",
            arrayOf("%$nome%"),
            null,
            null,
            null
        )
        
        val registros: MutableList<Cadastro> = mutableListOf()
        
        // Percorre o cursor e adiciona os resultados à lista
        while (cursor.moveToNext()) {
            val cadastro = Cadastro(
                cursor.getInt(ID),
                cursor.getString(NOME),
                cursor.getString(TELEFONE)
            )
            registros.add(cadastro)
        }
        
        cursor.close() // Fecha o cursor para liberar memória
        return registros
    }

    // companion object -> Permite criar membros estáticos (padrão Singleton para garantir uma única instância do banco)
    companion object {
        private const val ID = 0
        private const val NOME = 1
        private const val TELEFONE = 2
        private const val DATABASE_NOME = "banco.db"
        private const val TABLE_NAME = "cadastro"
        private const val DATABASE_VERSION = 1

        @Volatile
        private var INSTANCE: DatabaseHandler? = null

        // getInstance -> Retorna a instância única do DatabaseHandler (Singleton thread-safe)
        fun getInstance(context: Context): DatabaseHandler{
            return INSTANCE ?: synchronized(this) {
                val instance = DatabaseHandler(context.applicationContext)
                INSTANCE = instance
                return instance
            }
        }
    }
}
