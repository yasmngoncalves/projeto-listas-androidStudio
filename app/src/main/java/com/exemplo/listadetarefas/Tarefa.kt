package com.exemplo.listadetarefas

data class Tarefa(
    val id: Int,
    var titulo: String,
    var descricao: String = "",
    var concluida: Boolean = false
)