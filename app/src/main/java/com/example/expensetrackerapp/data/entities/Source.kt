package com.example.expensetrackerapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "source")
data class Source(
    val name: String,
    @PrimaryKey(autoGenerate = true)
    val sourceId: Int = 0
)