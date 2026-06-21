package com.example.customerlist.presentation.clients

import com.example.customerlist.ClientDisplayItem

object ClientsReducer {

    fun loading(previous: ClientsContract.State): ClientsContract.State =
        previous.copy(isLoading = true)

    fun clientsLoaded(previous: ClientsContract.State, items: List<ClientDisplayItem>): ClientsContract.State =
        previous.copy(items = items, isLoading = false)
}