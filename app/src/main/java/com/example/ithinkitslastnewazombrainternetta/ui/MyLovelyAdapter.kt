package com.example.ithinkitslastnewazombrainternetta.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ithinkitslastnewazombrainternetta.databinding.CardaItemeBinding

class MyLovelyAdapter(
    private val items: List<String>,
    private val onItemClick: (String) -> Unit
) : RecyclerView.Adapter<MyLovelyAdapter.ViewHolder>() {
     class ViewHolder(
        val binding: CardaItemeBinding,
        private val onItemClick: (String) -> Unit,
        private val items: List<String>
    ) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.card.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(items[position])
                }


            }
        }
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = CardaItemeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding, onItemClick, items)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        viewHolder.binding.textView2.text = items[position]
    }

    override fun getItemCount() = items.size
}
