package com.example.usandosqlite.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.example.usandosqlite.MainActivity
import com.example.usandosqlite.R
import com.example.usandosqlite.entity.Cadastro

// class -> Define o adapter personalizado herdando de BaseAdapter para gerenciar a exibição dos itens na ListView
// val context e val registros -> Parâmetros do construtor primário (contexto da aplicação e lista de dados)
class ElementoListaAdapter(val context: Context, val registros: MutableList<Cadastro>): BaseAdapter() {

    // getCount -> Retorna a quantidade total de itens que a lista possui
    override fun getCount(): Int {
       return registros.size
    }

    // getItem -> Retorna o objeto (Cadastro) correspondente à posição (index) informada na lista
    override fun getItem(position: Int): Any? {
        return registros.get(position)
    }

    // getItemId -> Retorna o ID único associado ao item na posição específica
    override fun getItemId(position: Int): Long {
        return registros.get(position).id.toLong()
    }

    // getView -> Responsável por inflar o layout XML de cada linha e preencher com os dados correspondentes
    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View? {
        // LayoutInflater -> Serviço do sistema usado para transformar o arquivo XML de layout em um objeto View utilizável no código
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

        // Infla o layout customizado "elemento_lista" para cada linha da lista
        val v = inflater.inflate(R.layout.elemento_lista , null)

        // findViewById -> Localiza os componentes de UI (ImageView, TextViews, ImageButton) dentro da linha inflada
        val ivIconeElementoLista = v.findViewById<ImageView>(R.id.ivIconeElementoLista)
        val tvNomeElementoLista = v.findViewById<TextView>(R.id.tvNomeElementoLista)
        val tvTelefoneElementoLista = v.findViewById<TextView>(R.id.tvTelefoneElementoLista)
        val btEditarElementoLista = v.findViewById<ImageButton>(R.id.btEditarElementoLista)

        // Atribui o nome e o telefone do objeto Cadastro da posição atual aos respectivos TextViews
        tvNomeElementoLista.text = registros.get(position).nome
        tvTelefoneElementoLista.text = registros.get(position).telefone

        // if/else -> Lógica condicional: alterna o ícone (estrela ligada/desligada) dependendo se a posição for par ou ímpar
        if (position % 2 == 0) {
            ivIconeElementoLista.setImageResource(android.R.drawable.star_big_on)
        } else {
            ivIconeElementoLista.setImageResource(android.R.drawable.star_big_off)
        }

        btEditarElementoLista.setOnClickListener {
            Toast.makeText(context, "Clicou no item: ${position}", Toast.LENGTH_SHORT).show()

            val intent = Intent(context, MainActivity::class.java)
            intent.putExtra("cod", registros.get(position).id )
            intent.putExtra("nome", registros.get(position).nome )
            intent.putExtra("telefone", registros.get(position).telefone )
            context.startActivity(intent)

        }

        // Retorna a View pronta e preenchida para ser exibida na ListView
        return v
    }
}
