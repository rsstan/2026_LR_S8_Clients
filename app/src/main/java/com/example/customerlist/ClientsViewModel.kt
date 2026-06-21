package com.example.customerlist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class ClientsViewModel : ViewModel() {
    private val _clients = MutableLiveData<List<Client>>(emptyList())
    val clients: LiveData<List<Client>> get() = _clients

    fun reloadClients() {
        _clients.value = ClientRepository.getClients()
    }
}
