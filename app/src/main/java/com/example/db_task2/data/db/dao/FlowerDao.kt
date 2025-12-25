package com.example.db_task2.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.db_task2.data.db.entity.FlowerEntity

@Dao
interface FlowerDao {

    @Insert
    suspend fun insertFlowers(flowers: List<FlowerEntity>)

    @Query("SELECT * FROM flowers")
    suspend fun getAllFlowers(): List<FlowerEntity>

    @Query("SELECT * FROM flowers WHERE id = :flowerId")
    suspend fun getFlowerById(flowerId: Int): FlowerEntity?

    @Query("UPDATE flowers SET count = count - :amount WHERE id = :id")
    suspend fun decreaseFlowerCount(id: Int, amount: Int)
}
