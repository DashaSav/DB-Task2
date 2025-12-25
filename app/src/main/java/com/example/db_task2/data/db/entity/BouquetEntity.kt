package com.example.db_task2.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bouquets")
data class BouquetEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val price: Double,
    val isAvailable: Boolean = true,
    val decoration: String? = null,
)
