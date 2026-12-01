package com.example.usandosqlite.entity

// data class -> Uma classe de dados em Kotlin especializada em armazenar estado e dados (gera automaticamente toString, equals, hashCode e copy)
// val id, val nome, val telefone -> Propriedades imutáveis que representam os campos da entidade de cadastro
data class Cadastro(
    val id: Int,
    val nome: String,
    val telefone: String
)
