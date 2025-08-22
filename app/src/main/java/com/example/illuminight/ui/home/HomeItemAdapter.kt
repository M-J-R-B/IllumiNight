package com.example.illuminight.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.illuminight.databinding.ItemHomeBinding

class HomeItemAdapter : RecyclerView.Adapter<HomeItemAdapter.VH>() {
    private val items = mutableListOf<String>()

    fun submit(newItems: List<String>) {
        items.clear(); items.addAll(newItems); notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemHomeBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) { holder.bind(items[position]) }
    override fun getItemCount() = items.size

    class VH(private val binding: ItemHomeBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(text: String) { binding.tvItem.text = text }
    }
}
