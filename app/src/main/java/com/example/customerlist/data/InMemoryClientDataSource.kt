package com.example.customerlist.data

import com.example.customerlist.Client
import com.example.customerlist.ClientCategory
import com.example.customerlist.ClientCategoryType

class InMemoryClientDataSource : ClientDataSource {
    private val clients = mutableListOf(
        Client(1, "Alice Smith", ClientCategoryType.REGULAR),
        Client(2, "Bob Johnson", ClientCategoryType.PREMIUM),
        Client(3, "Carol White", ClientCategoryType.VIP),
        Client(4, "David Brown", ClientCategoryType.REGULAR),
        Client(5, "Eva Green", ClientCategoryType.PREMIUM),
    )

    private val categories = mutableMapOf(
        ClientCategoryType.REGULAR to ClientCategory(ClientCategoryType.REGULAR, "Regular", 1.0),
        ClientCategoryType.PREMIUM to ClientCategory(ClientCategoryType.PREMIUM, "Premium", 5.0),
        ClientCategoryType.VIP to ClientCategory(ClientCategoryType.VIP, "VIP", 10.0),
    )

    override fun getClients(): List<Client> = clients.toList()
    override fun getClient(id: Int): Client? = clients.find { it.id == id }
    override fun updateClient(client: Client) {
        val index = clients.indexOfFirst { it.id == client.id }
        if (index >= 0) clients[index] = client
    }
    override fun getCategories(): Map<ClientCategoryType, ClientCategory> = categories.toMap()
    override fun getCategory(type: ClientCategoryType): ClientCategory? = categories[type]
    override fun updateCategory(category: ClientCategory) { categories[category.type] = category }
}
