package com.example.db_task2.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "flowers")
data class FlowerEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val type: String,
    val color: String,
    val price: Double,
    val count: Int = 100,
    @ColumnInfo(defaultValue = "Russia") val country: String = "Russia"
)
