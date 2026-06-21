package com.example.customerlist.domain

import com.example.customerlist.ClientCategory
import com.example.customerlist.ClientCategoryType
import com.example.customerlist.data.ClientDataSource

class CategoryInteractor(private val dataSource: ClientDataSource) {

    fun getCategories(): Map<ClientCategoryType, ClientCategory> = dataSource.getCategories()

    fun saveCategories(regularCashback: Double, premiumCashback: Double, vipCashback: Double) {
        val cats = dataSource.getCategories()
        cats[ClientCategoryType.REGULAR]?.let { dataSource.updateCategory(it.copy(cashback = regularCashback)) }
        cats[ClientCategoryType.PREMIUM]?.let { dataSource.updateCategory(it.copy(cashback = premiumCashback)) }
        cats[ClientCategoryType.VIP]?.let { dataSource.updateCategory(it.copy(cashback = vipCashback)) }
    }
}