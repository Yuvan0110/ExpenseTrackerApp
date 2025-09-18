package com.example.expensetrackerapp.data.dao

import androidx.room.*
import com.example.expensetrackerapp.data.entities.Source
import kotlinx.coroutines.flow.Flow

@Dao
interface SourceDao {

    @Insert
    suspend fun insertSource(source: Source): Long

    @Update
    suspend fun updateSource(source: Source)

    @Delete
    suspend fun deleteSource(source: Source)

    @Query("SELECT * FROM source")
    fun getAllSources(): Flow<List<Source>>

}
