package com.example.expensetrackerapp.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "user")
data class User(
    val name: String,
    @PrimaryKey(autoGenerate = true)
    val userId: Int = 0
)
