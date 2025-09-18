package com.example.expensetrackerapp.data.repositoryImpl

import com.example.expensetrackerapp.data.dao.UserDao
import com.example.expensetrackerapp.data.entities.User
import com.example.expensetrackerapp.data.repository.UserRepository

class UserRepositoryImpl(
    private val userDao: UserDao
) : UserRepository {

    override suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }

    override suspend fun updateUser(user: User) {
        userDao.updateUser(user)
    }

    override suspend fun deleteUser(user: User) {
        return userDao.deleteUser(user)
    }
}
