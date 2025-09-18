package com.example.expensetrackerapp.data.entities

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "transactions",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["categoryId"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Source::class,
            parentColumns = ["sourceId"],
            childColumns = ["sourceId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Transaction(
    val amount: Double,
    val description: String,
    val timestamp: String,
    val type: String,
    val sourceId: Int? =0,
    val categoryId: Int? = 0,
    @PrimaryKey(autoGenerate = true)
    val transactionId: Int = 0
)
