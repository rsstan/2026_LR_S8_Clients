package com.example.customerlist.presentation.categories

object CategoriesContract {

    sealed interface Intent {
        data object Load : Intent
        data class SaveAll(
            val regularCashback: Double,
            val premiumCashback: Double,
            val vipCashback: Double
        ) : Intent
    }

    data class State(
        val regularCashback: Double = 0.0,
        val premiumCashback: Double = 0.0,
        val vipCashback: Double = 0.0,
        val isLoading: Boolean = false
    )

    sealed interface Effect {
        data object NavigateBack : Effect
        data class ShowMessage(val text: String) : Effect
    }
}