package com.example.expensetrackerapp.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "budget",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["categoryId"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Budget(
    val amount: Double,
    val startDate: String,
    val endDate: String,
    val categoryId: Int,
    @PrimaryKey(autoGenerate = true)
    val budgetId: Int = 0
)
