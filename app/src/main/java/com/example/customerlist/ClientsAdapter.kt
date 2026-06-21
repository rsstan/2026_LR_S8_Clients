package com.example.customerlist

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.customerlist.databinding.ItemClientBinding

class ClientsAdapter(
    private val onEditClick: (Int) -> Unit
) : ListAdapter<ClientDisplayItem, ClientsAdapter.ClientViewHolder>(DiffCallback()) {

    inner class ClientViewHolder(private val binding: ItemClientBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ClientDisplayItem) {
            binding.clientName.text = item.name
            binding.clientCategory.text = item.categoryLabel
            binding.root.setOnClickListener { onEditClick(item.id) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientViewHolder {
        val binding = ItemClientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ClientViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ClientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DiffCallback : DiffUtil.ItemCallback<ClientDisplayItem>() {
        override fun areItemsTheSame(oldItem: ClientDisplayItem, newItem: ClientDisplayItem) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: ClientDisplayItem, newItem: ClientDisplayItem) = oldItem == newItem
    }
}