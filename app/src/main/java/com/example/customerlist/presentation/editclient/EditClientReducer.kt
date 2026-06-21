package com.example.customerlist.presentation.editclient

import com.example.customerlist.Client

object EditClientReducer {

    fun loading(previous: EditClientContract.State): EditClientContract.State =
        previous.copy(isLoading = true)

    fun clientLoaded(previous: EditClientContract.State, client: Client): EditClientContract.State =
        previous.copy(
            name = client.name,
            selectedCategory = client.category,
            isLoading = false
        )
}