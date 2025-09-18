package com.example.expensetrackerapp.data.repository

import com.example.expensetrackerapp.data.entities.User

interface UserRepository {

    suspend fun insertUser(user: User)

    suspend fun updateUser(user: User)
    suspend fun deleteUser(user: User)

}
