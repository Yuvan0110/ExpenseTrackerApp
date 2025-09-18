package com.example.expensetrackerapp.data.repository

import com.example.expensetrackerapp.data.entities.Category
import com.example.expensetrackerapp.data.entities.Source
import kotlinx.coroutines.flow.Flow

interface SourceRepository {

    suspend fun insertSource(source: Source)

    suspend fun updateSource(source: Source)

    suspend fun deleteSource(source: Source)

    fun getAllSource(): Flow<List<Source>>

}