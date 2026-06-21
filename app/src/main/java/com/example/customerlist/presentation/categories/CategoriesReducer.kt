package com.example.customerlist.presentation.categories

import com.example.customerlist.ClientCategory
import com.example.customerlist.ClientCategoryType

object CategoriesReducer {

    fun loading(previous: CategoriesContract.State): CategoriesContract.State =
        previous.copy(isLoading = true)

    fun categoriesLoaded(
        previous: CategoriesContract.State,
        categories: Map<ClientCategoryType, ClientCategory>
    ): CategoriesContract.State = previous.copy(
        regularCashback = categories[ClientCategoryType.REGULAR]?.cashback ?: 0.0,
        premiumCashback = categories[ClientCategoryType.PREMIUM]?.cashback ?: 0.0,
        vipCashback = categories[ClientCategoryType.VIP]?.cashback ?: 0.0,
        isLoading = false
    )
}