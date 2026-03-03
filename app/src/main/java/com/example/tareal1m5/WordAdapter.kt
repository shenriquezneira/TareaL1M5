package com.example.tareal1m5

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.tareal1m5.databinding.WordItemListBinding

interface WordClickedListener{
    fun onWordClicked(textWord: String?, index :Int?)
}

class WordAdapter(private val textWords: MutableList<String?>, private val wordClickedListener: WordClickedListener) :
    RecyclerView.Adapter<WordAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        //val view=  LayoutInflater
        //.from(parent.context)
        // .inflate(R.layout.word_item_list,parent,false)

        val binding = WordItemListBinding.inflate(
            LayoutInflater.from(parent.getContext()), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val elemento = textWords.get(position)
        holder.binding.textViewMessage.setText(elemento)
        holder.itemView.setOnClickListener { wordClickedListener.onWordClicked(elemento, position) }

    }

    override fun getItemCount(): Int {
        return textWords.size
    }

   inner class ViewHolder(val binding: WordItemListBinding) :
        RecyclerView.ViewHolder(binding.getRoot())


    }
