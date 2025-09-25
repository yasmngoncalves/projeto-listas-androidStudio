package com.exemplo.listadetarefas

import android.app.AlertDialog
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {
    
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: TarefaAdapter
    private lateinit var fabAdicionar: FloatingActionButton
    private val listaTarefas = mutableListOf<Tarefa>()
    private var proximoId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        inicializarViews()
        configurarRecyclerView()
        configurarFab()
        adicionarTarefasExemplo()
    }
    
    private fun inicializarViews() {
        recyclerView = findViewById(R.id.recyclerViewTarefas)
        fabAdicionar = findViewById(R.id.fabAdicionar)
    }
    
    private fun configurarRecyclerView() {
        adapter = TarefaAdapter(
            tarefas = listaTarefas,
            onTarefaClick = { tarefa ->
                editarTarefa(tarefa)
            },
            onTarefaLongClick = { tarefa ->
                confirmarRemocaoTarefa(tarefa)
            }
        )
        
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter
    }
    
    private fun configurarFab() {
        fabAdicionar.setOnClickListener {
            mostrarDialogoAdicionarTarefa()
        }
    }
    
    private fun mostrarDialogoAdicionarTarefa() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_adicionar_tarefa, null)
        val editTitulo = dialogView.findViewById<EditText>(R.id.editTitulo)
        val editDescricao = dialogView.findViewById<EditText>(R.id.editDescricao)
        
        AlertDialog.Builder(this)
            .setTitle("Nova Tarefa")
            .setView(dialogView)
            .setPositiveButton("Adicionar") { _, _ ->
                val titulo = editTitulo.text.toString().trim()
                val descricao = editDescricao.text.toString().trim()
                
                if (titulo.isNotEmpty()) {
                    val novaTarefa = Tarefa(
                        id = proximoId++,
                        titulo = titulo,
                        descricao = descricao
                    )
                    adapter.adicionarTarefa(novaTarefa)
                    Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "O título é obrigatório!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
    
    private fun editarTarefa(tarefa: Tarefa) {
        val dialogView = layoutInflater.inflate(R.layout.dialog_adicionar_tarefa, null)
        val editTitulo = dialogView.findViewById<EditText>(R.id.editTitulo)
        val editDescricao = dialogView.findViewById<EditText>(R.id.editDescricao)
        
        editTitulo.setText(tarefa.titulo)
        editDescricao.setText(tarefa.descricao)
        
        AlertDialog.Builder(this)
            .setTitle("Editar Tarefa")
            .setView(dialogView)
            .setPositiveButton("Salvar") { _, _ ->
                val novoTitulo = editTitulo.text.toString().trim()
                val novaDescricao = editDescricao.text.toString().trim()
                
                if (novoTitulo.isNotEmpty()) {
                    tarefa.titulo = novoTitulo
                    tarefa.descricao = novaDescricao
                    adapter.notifyDataSetChanged()
                    Toast.makeText(this, "Tarefa atualizada!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "O título é obrigatório!", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
    
    private fun confirmarRemocaoTarefa(tarefa: Tarefa) {
        AlertDialog.Builder(this)
            .setTitle("Remover Tarefa")
            .setMessage("Deseja realmente remover a tarefa \"${tarefa.titulo}\"?")
            .setPositiveButton("Remover") { _, _ ->
                adapter.removerTarefa(tarefa)
                Toast.makeText(this, "Tarefa removida!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
    
    private fun adicionarTarefasExemplo() {
        val tarefasExemplo = listOf(
            Tarefa(proximoId++, "Estudar Kotlin", "Revisar conceitos básicos de programação"),
            Tarefa(proximoId++, "Fazer compras", "Leite, pão, ovos"),
            Tarefa(proximoId++, "Exercitar-se", "30 minutos de caminhada")
        )
        
        tarefasExemplo.forEach { tarefa ->
            adapter.adicionarTarefa(tarefa)
        }
    }
}