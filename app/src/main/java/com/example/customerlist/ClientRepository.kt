package com.example.customerlist

object ClientRepository {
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

    fun getClients(): List<Client> = clients.toList()

    fun getClient(id: Int): Client? = clients.find { it.id == id }

    fun updateClient(client: Client) {
        val index = clients.indexOfFirst { it.id == client.id }
        if (index >= 0) clients[index] = client
    }

    fun getCategories(): Map<ClientCategoryType, ClientCategory> = categories.toMap()

    fun getCategory(type: ClientCategoryType): ClientCategory? = categories[type]

    fun updateCategory(category: ClientCategory) {
        categories[category.type] = category
    }
}
