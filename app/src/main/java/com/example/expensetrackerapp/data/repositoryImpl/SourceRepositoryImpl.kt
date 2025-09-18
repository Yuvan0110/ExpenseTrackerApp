package com.example.expensetrackerapp.data.repositoryImpl

import com.example.expensetrackerapp.data.dao.SourceDao
import com.example.expensetrackerapp.data.entities.Source
import com.example.expensetrackerapp.data.entities.User
import com.example.expensetrackerapp.data.repository.SourceRepository
import com.example.expensetrackerapp.data.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class SourceRepositoryImpl(
    private val sourceDao: SourceDao
): SourceRepository{

    override suspend fun insertSource(source: Source) {
        sourceDao.insertSource(source)
    }

    override suspend fun updateSource(source: Source) {
        sourceDao.updateSource(source)
    }

    override suspend fun deleteSource(source: Source) {
        sourceDao.deleteSource(source)
    }

    override fun getAllSource(): Flow<List<Source>> {
       return sourceDao.getAllSources()
    }

}