package com.example.customerlist.presentation.editclient

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.customerlist.ClientCategoryType
import com.example.customerlist.domain.ClientInteractor
import com.example.customerlist.presentation.editclient.EditClientContract.Effect
import com.example.customerlist.presentation.editclient.EditClientContract.Intent
import com.example.customerlist.presentation.editclient.EditClientContract.State
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class EditClientViewModel(
    private val clientInteractor: ClientInteractor
) : ViewModel() {

    private val intents = Channel<Intent>(Channel.UNLIMITED)

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: SharedFlow<Effect> = _effect.asSharedFlow()

    private var clientId: Int = -1

    init {
        viewModelScope.launch {
            intents.receiveAsFlow().collect(::handleIntent)
        }
    }

    fun accept(intent: Intent) {
        viewModelScope.launch { intents.send(intent) }
    }

    private suspend fun handleIntent(intent: Intent) {
        when (intent) {
            is Intent.Load -> loadClient(intent.id)
            is Intent.Save -> saveClient(intent.name, intent.category)
        }
    }

    private fun loadClient(id: Int) {
        clientId = id
        _state.value = EditClientReducer.loading(_state.value)
        val client = clientInteractor.getClient(id)
        if (client != null) {
            _state.value = EditClientReducer.clientLoaded(_state.value, client)
        } else {
            _state.value = _state.value.copy(isLoading = false)
            viewModelScope.launch { _effect.emit(Effect.ShowError("Client not found")) }
        }
    }

    private suspend fun saveClient(name: String, category: ClientCategoryType) {
        clientInteractor.updateClient(clientId, name, category)
        _effect.emit(Effect.NavigateBack)
    }
}