package com.example.customerlist

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class CategoriesViewModel : ViewModel() {
    private val _categories = MutableLiveData<Map<ClientCategoryType, ClientCategory>>()
    val categories: LiveData<Map<ClientCategoryType, ClientCategory>> get() = _categories

    fun loadCategories() {
        _categories.value = ClientRepository.getCategories()
    }

    fun saveCategories(regularCashback: Double, premiumCashback: Double, vipCashback: Double) {
        val cats = ClientRepository.getCategories()
        cats[ClientCategoryType.REGULAR]?.let {
            ClientRepository.updateCategory(it.copy(cashback = regularCashback))
        }
        cats[ClientCategoryType.PREMIUM]?.let {
            ClientRepository.updateCategory(it.copy(cashback = premiumCashback))
        }
        cats[ClientCategoryType.VIP]?.let {
            ClientRepository.updateCategory(it.copy(cashback = vipCashback))
        }
        _categories.value = ClientRepository.getCategories()
    }
}
