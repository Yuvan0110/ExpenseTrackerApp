package com.example.expensetrackerapp

import android.app.Application
import com.example.expensetrackerapp.data.AppContainer
import com.example.expensetrackerapp.data.AppDataContainer

class ExpenseTrackerApplication: Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }

}