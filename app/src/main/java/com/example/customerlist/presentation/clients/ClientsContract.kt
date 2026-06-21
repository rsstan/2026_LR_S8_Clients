package com.example.customerlist.presentation.clients

import com.example.customerlist.ClientDisplayItem

object ClientsContract {

    sealed interface Intent {
        data object Load : Intent
        data class ClientClicked(val id: Int) : Intent
        data object CategoriesClicked : Intent
    }

    data class State(
        val items: List<ClientDisplayItem> = emptyList(),
        val isLoading: Boolean = false
    )

    sealed interface Effect {
        data class NavigateToEditClient(val id: Int) : Effect
        data object NavigateToCategories : Effect
    }
}