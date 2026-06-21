package com.example.customerlist.presentation.editclient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.customerlist.domain.ClientInteractor

class EditClientViewModelFactory(
    private val clientInteractor: ClientInteractor
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EditClientViewModel::class.java)) {
            return EditClientViewModel(clientInteractor) as T
        }
        error("Unknown ViewModel class: ${modelClass.name}")
    }
}