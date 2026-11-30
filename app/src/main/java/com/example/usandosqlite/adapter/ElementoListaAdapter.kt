package com.example.usandosqlite.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import com.example.usandosqlite.R
//import androidx.core.R
import com.example.usandosqlite.entity.Cadastro

class ElementoListaAdapter(val context: Context, val registros: MutableList<Cadastro>): BaseAdapter() {
    override fun getCount(): Int {
       return registros.size
    }

    override fun getItem(position: Int): Any? {
        return registros.get(position)
    }

    override fun getItemId(position: Int): Long {
        return registros.get(position).id.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup?
    ): View? {
        val inflater = context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

        val v = inflater.inflate(R.layout.elemento_lista , null)

        val ivIconeElementoLista = v.findViewById<ImageView>(R.id.ivIconeElementoLista)
        val tvNomeElementoLista = v.findViewById<TextView>(R.id.tvNomeElementoLista)
        val tvTelefoneElementoLista = v.findViewById<TextView>(R.id.tvTelefoneElementoLista)
        val btEditarElementoLista = v.findViewById<ImageButton>(R.id.btEditarElementoLista)

        tvNomeElementoLista.text = registros.get(position).nome
        tvTelefoneElementoLista.text = registros.get(position).telefone

        if (position % 2 == 0) {
            ivIconeElementoLista.setImageResource(android.R.drawable.star_big_on)
        } else {
            ivIconeElementoLista.setImageResource(android.R.drawable.star_big_off)

        }

        return v
    }
}