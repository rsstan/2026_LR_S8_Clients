package com.example.customerlist.presentation.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.customerlist.domain.CategoryInteractor
import com.example.customerlist.presentation.categories.CategoriesContract.Effect
import com.example.customerlist.presentation.categories.CategoriesContract.Intent
import com.example.customerlist.presentation.categories.CategoriesContract.State
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class CategoriesViewModel(
    private val categoryInteractor: CategoryInteractor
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
            Intent.Load -> loadCategories()
            is Intent.SaveAll -> saveAll(intent.regularCashback, intent.premiumCashback, intent.vipCashback)
        }
    }

    private fun loadCategories() {
        _state.value = CategoriesReducer.loading(_state.value)
        _state.value = CategoriesReducer.categoriesLoaded(_state.value, categoryInteractor.getCategories())
    }

    private suspend fun saveAll(regular: Double, premium: Double, vip: Double) {
        categoryInteractor.saveCategories(regular, premium, vip)
        _effect.emit(Effect.ShowMessage("Saved"))
        _effect.emit(Effect.NavigateBack)
    }
}