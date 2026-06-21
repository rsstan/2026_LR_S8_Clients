package com.example.customerlist

import android.app.Application
import com.example.customerlist.di.AppContainer

class ClientsApplication : Application() {
    val appContainer: AppContainer by lazy { AppContainer() }
}
