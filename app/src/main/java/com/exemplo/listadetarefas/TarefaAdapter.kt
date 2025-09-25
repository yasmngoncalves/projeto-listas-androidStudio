package com.exemplo.listadetarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TarefaAdapter(
    private val tarefas: MutableList<Tarefa>,
    private val onTarefaClick: (Tarefa) -> Unit,
    private val onTarefaLongClick: (Tarefa) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.TarefaViewHolder>() {

    class TarefaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val checkBox: CheckBox = itemView.findViewById(R.id.checkBoxTarefa)
        val textTitulo: TextView = itemView.findViewById(R.id.textTitulo)
        val textDescricao: TextView = itemView.findViewById(R.id.textDescricao)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TarefaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return TarefaViewHolder(view)
    }

    override fun onBindViewHolder(holder: TarefaViewHolder, position: Int) {
        val tarefa = tarefas[position]
        
        holder.checkBox.isChecked = tarefa.concluida
        holder.textTitulo.text = tarefa.titulo
        holder.textDescricao.text = tarefa.descricao
        
        // Aplicar estilo de texto riscado se a tarefa estiver concluída
        if (tarefa.concluida) {
            holder.textTitulo.paintFlags = holder.textTitulo.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
            holder.textDescricao.paintFlags = holder.textDescricao.paintFlags or android.graphics.Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            holder.textTitulo.paintFlags = holder.textTitulo.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.textDescricao.paintFlags = holder.textDescricao.paintFlags and android.graphics.Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }
        
        holder.checkBox.setOnCheckedChangeListener { _, isChecked ->
            tarefa.concluida = isChecked
            notifyItemChanged(position)
        }
        
        holder.itemView.setOnClickListener {
            onTarefaClick(tarefa)
        }
        
        holder.itemView.setOnLongClickListener {
            onTarefaLongClick(tarefa)
            true
        }
    }

    override fun getItemCount(): Int = tarefas.size

    fun adicionarTarefa(tarefa: Tarefa) {
        tarefas.add(tarefa)
        notifyItemInserted(tarefas.size - 1)
    }

    fun removerTarefa(tarefa: Tarefa) {
        val position = tarefas.indexOf(tarefa)
        if (position != -1) {
            tarefas.removeAt(position)
            notifyItemRemoved(position)
        }
    }
}