package com.example.customerlist.presentation.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.customerlist.domain.CategoryInteractor

class CategoriesViewModelFactory(
    private val categoryInteractor: CategoryInteractor
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CategoriesViewModel::class.java)) {
            return CategoriesViewModel(categoryInteractor) as T
        }
        error("Unknown ViewModel class: ${modelClass.name}")
    }
}
