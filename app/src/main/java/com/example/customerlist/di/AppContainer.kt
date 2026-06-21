package com.example.customerlist.di

import com.example.customerlist.data.ClientDataSource
import com.example.customerlist.data.InMemoryClientDataSource
import com.example.customerlist.domain.CategoryInteractor
import com.example.customerlist.domain.ClientInteractor
import com.example.customerlist.presentation.categories.CategoriesViewModelFactory
import com.example.customerlist.presentation.clients.ClientsViewModelFactory
import com.example.customerlist.presentation.editclient.EditClientViewModelFactory

class AppContainer {

    private val clientDataSource: ClientDataSource = InMemoryClientDataSource()

    private val clientInteractor = ClientInteractor(clientDataSource)
    private val categoryInteractor = CategoryInteractor(clientDataSource)

    val clientsViewModelFactory = ClientsViewModelFactory(clientInteractor)
    val editClientViewModelFactory = EditClientViewModelFactory(clientInteractor)
    val categoriesViewModelFactory = CategoriesViewModelFactory(categoryInteractor)
}
