package com.example.db_task2.data.db.entity

import androidx.room.ColumnInfo
import androidx.room.Entity

@Entity(
    tableName = "flowers_bouquets",
    primaryKeys = ["bouquet_id", "flower_id"]
)
data class FlowerBouquetEntity(
    @ColumnInfo("flower_id") val flowerId: Int,
    @ColumnInfo("bouquet_id") val bouquetId: Int,
    val count: Int,
)
