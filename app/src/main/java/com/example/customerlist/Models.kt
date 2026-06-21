package com.example.customerlist

enum class ClientCategoryType { REGULAR, PREMIUM, VIP }

data class ClientCategory(
    val type: ClientCategoryType,
    val title: String,
    val cashback: Double
)

data class Client(
    val id: Int,
    val name: String,
    val category: ClientCategoryType
)

data class ClientDisplayItem(val id: Int, val name: String, val categoryLabel: String)
