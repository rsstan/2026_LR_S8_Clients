package com.example.customerlist

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

class ClientsAdapter(
    private val onEditClick: (Client) -> Unit
) : ListAdapter<Client, ClientsAdapter.ClientViewHolder>(DiffCallback()) {

    inner class ClientViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        private val nameText: TextView = view.findViewById(R.id.clientName)
        private val categoryText: TextView = view.findViewById(R.id.clientCategory)

        fun bind(client: Client) {
            val category = ClientRepository.getCategory(client.category)
            nameText.text = client.name
            categoryText.text = "${client.category.name} — Cashback: ${category?.cashback ?: 0.0}%"
            itemView.setOnClickListener { onEditClick(client) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ClientViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_client, parent, false)
        return ClientViewHolder(view)
    }

    override fun onBindViewHolder(holder: ClientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class DiffCallback : DiffUtil.ItemCallback<Client>() {
        override fun areItemsTheSame(oldItem: Client, newItem: Client) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Client, newItem: Client) = oldItem == newItem
    }
}
