package com.example.expensetrackerapp.data

import android.content.Context
import com.example.expensetrackerapp.data.repository.CategoryRepository
import com.example.expensetrackerapp.data.repository.SourceRepository
import com.example.expensetrackerapp.data.repository.TransactionRepository
import com.example.expensetrackerapp.data.repository.TransactionRepositoryImpl
import com.example.expensetrackerapp.data.repository.UserRepository
import com.example.expensetrackerapp.data.repositoryImpl.CategoryRepositoryImpl
import com.example.expensetrackerapp.data.repositoryImpl.SourceRepositoryImpl
import com.example.expensetrackerapp.data.repositoryImpl.UserRepositoryImpl

interface AppContainer {
    val transactionRepository: TransactionRepository
    val categoryRepository: CategoryRepository
    val userRepository: UserRepository
    val sourceRepository: SourceRepository
}

class AppDataContainer(private val context: Context) : AppContainer {

    override val transactionRepository: TransactionRepository by lazy {
        TransactionRepositoryImpl(AppDatabase.Companion.getDatabase(context).transactionDao())
    }

    override val categoryRepository: CategoryRepository by lazy {
        CategoryRepositoryImpl(AppDatabase.Companion.getDatabase(context).categoryDao())
    }

    override val userRepository: UserRepository by lazy {
        UserRepositoryImpl(AppDatabase.Companion.getDatabase(context).userDao())
    }

    override val sourceRepository: SourceRepository by lazy {
        SourceRepositoryImpl(AppDatabase.Companion.getDatabase(context).sourceDao())
    }

}
