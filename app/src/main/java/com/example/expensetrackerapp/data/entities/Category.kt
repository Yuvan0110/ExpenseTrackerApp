package com.example.expensetrackerapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "category")
data class Category(
    val name: String,
    @PrimaryKey(autoGenerate = true)
    val categoryId: Int = 0
)
