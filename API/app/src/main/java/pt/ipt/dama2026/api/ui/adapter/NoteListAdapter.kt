package pt.ipt.dama2026.api.ui.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import pt.ipt.dama2026.api.databinding.NoteItemBinding
import pt.ipt.dama2026.api.model.Note


/**
 * 'ferramenta' para traduzir os dados que recebemos da API
 * e 'adaptá-los' para os objetos que os vão utilizar
 */
class NoteListAdapter(
    private val notes: List<Note>,
    private val noteClick: (Note) -> Unit
) : RecyclerView.Adapter<NoteListAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = NoteItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    /**
     * processa cada uma das Notas lidas da API
     * Entrega esses dados à função que, efetivamente, processa
     * o conteúdo de cada nota
     */
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bindView(notes[position], noteClick)
    }

    /**
     * devolve o número de notas recebidas da API
     */
    override fun getItemCount(): Int = notes.size

    /**
     * atribui os valores da 'note' ao objeto que os vai representar na interface
     */
    class ViewHolder(private val binding: NoteItemBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bindView(note: Note, noteClick: (Note) -> Unit) {
            binding.noteItemTitle.text = note.title
            binding.noteItemDescription.text = note.description

            //qd clicado
            binding.root.setOnClickListener { noteClick(note) }
        }
    }
}