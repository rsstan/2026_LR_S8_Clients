package com.example.customerlist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class EditClientViewModel : ViewModel() {
    private val _client = MutableLiveData<Client?>()
    val client: LiveData<Client?> get() = _client

    fun loadClient(id: Int) {
        _client.value = ClientRepository.getClient(id)
    }

    fun saveClient(name: String, category: ClientCategoryType) {
        val current = _client.value ?: return
        ClientRepository.updateClient(current.copy(name = name, category = category))
    }
}
