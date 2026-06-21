package com.example.customerlist.presentation.editclient

import com.example.customerlist.ClientCategoryType

object EditClientContract {

    sealed interface Intent {
        data class Load(val id: Int) : Intent
        data class Save(val name: String, val category: ClientCategoryType) : Intent
    }

    data class State(
        val name: String = "",
        val selectedCategory: ClientCategoryType = ClientCategoryType.REGULAR,
        val isLoading: Boolean = false
    )

    sealed interface Effect {
        data object NavigateBack : Effect
        data class ShowError(val message: String) : Effect
    }
}