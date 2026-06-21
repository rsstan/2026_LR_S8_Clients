package com.example.customerlist.presentation.clients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.customerlist.domain.ClientInteractor

class ClientsViewModelFactory(
    private val clientInteractor: ClientInteractor
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ClientsViewModel::class.java)) {
            return ClientsViewModel(clientInteractor) as T
        }
        error("Unknown ViewModel class: ${modelClass.name}")
    }
}