package com.example.customerlist.presentation.clients

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.customerlist.domain.ClientInteractor
import com.example.customerlist.presentation.clients.ClientsContract.Effect
import com.example.customerlist.presentation.clients.ClientsContract.Intent
import com.example.customerlist.presentation.clients.ClientsContract.State
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class ClientsViewModel(
    private val clientInteractor: ClientInteractor
) : ViewModel() {

    private val intents = Channel<Intent>(Channel.UNLIMITED)

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: SharedFlow<Effect> = _effect.asSharedFlow()

    init {
        viewModelScope.launch {
            intents.receiveAsFlow().collect(::handleIntent)
        }
        accept(Intent.Load)
    }

    fun accept(intent: Intent) {
        viewModelScope.launch { intents.send(intent) }
    }

    private suspend fun handleIntent(intent: Intent) {
        when (intent) {
            Intent.Load -> loadClients()
            is Intent.ClientClicked -> _effect.emit(Effect.NavigateToEditClient(intent.id))
            Intent.CategoriesClicked -> _effect.emit(Effect.NavigateToCategories)
        }
    }

    private fun loadClients() {
        _state.value = ClientsReducer.loading(_state.value)
        _state.value = ClientsReducer.clientsLoaded(_state.value, clientInteractor.getClientDisplayItems())
    }
}