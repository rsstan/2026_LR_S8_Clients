package com.example.customerlist.domain

import com.example.customerlist.Client
import com.example.customerlist.ClientCategoryType
import com.example.customerlist.ClientDisplayItem
import com.example.customerlist.data.ClientDataSource

class ClientInteractor(private val dataSource: ClientDataSource) {

    fun getClientDisplayItems(): List<ClientDisplayItem> {
        val categories = dataSource.getCategories()
        return dataSource.getClients().map { client ->
            val cat = categories[client.category]
            ClientDisplayItem(
                id = client.id,
                name = client.name,
                categoryLabel = "${client.category.name} — Cashback: ${cat?.cashback ?: 0.0}%"
            )
        }
    }

    fun getClient(id: Int): Client? = dataSource.getClient(id)

    fun updateClient(id: Int, name: String, category: ClientCategoryType) {
        val current = dataSource.getClient(id) ?: return
        dataSource.updateClient(current.copy(name = name, category = category))
    }
}
