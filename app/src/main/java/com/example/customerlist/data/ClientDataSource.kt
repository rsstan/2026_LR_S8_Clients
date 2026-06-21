package com.example.customerlist.data

import com.example.customerlist.Client
import com.example.customerlist.ClientCategory
import com.example.customerlist.ClientCategoryType

interface ClientDataSource {
    fun getClients(): List<Client>
    fun getClient(id: Int): Client?
    fun updateClient(client: Client)
    fun getCategories(): Map<ClientCategoryType, ClientCategory>
    fun getCategory(type: ClientCategoryType): ClientCategory?
    fun updateCategory(category: ClientCategory)
}
