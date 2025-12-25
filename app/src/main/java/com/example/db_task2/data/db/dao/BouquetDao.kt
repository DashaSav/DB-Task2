package com.example.db_task2.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.db_task2.data.db.entity.BouquetEntity
import com.example.db_task2.data.db.entity.FlowerBouquetEntity
import com.example.db_task2.data.db.entity.FlowerEntity

@Dao
interface BouquetDao {

    @Insert
    suspend fun insertBouquets(bouquets: List<BouquetEntity>)

    @Query("SELECT * FROM bouquets WHERE isAvailable = 1")
    suspend fun getAvailableBouquets(): List<BouquetEntity>

    @Query("SELECT * FROM bouquets")
    suspend fun getAllBouquets(): List<BouquetEntity>

    @Query("UPDATE bouquets SET isAvailable = :isAvailable WHERE id = :bouquetId")
    suspend fun updateBouquetAvailability(bouquetId: Int, isAvailable: Boolean)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBouquetFlowers(crossRefs: List<FlowerBouquetEntity>)

    @Query("""
        SELECT flowers.*
        FROM bouquets
        JOIN flowers_bouquets ON bouquets.id = flowers_bouquets.bouquet_id
        JOIN flowers ON flowers.id = flowers_bouquets.flower_id
        WHERE bouquets.id = :bouquetId
    """)
    suspend fun getBouquetWithFlowers(bouquetId: Int): List<FlowerEntity>

    @Query("SELECT * FROM flowers_bouquets WHERE bouquet_id = :bouquetId")
    suspend fun getFlowersForBouquet(bouquetId: Int): List<FlowerBouquetEntity>

    @Query("""
        SELECT MIN(f.count / fb.count) as availableCount
        FROM flowers_bouquets fb
        JOIN flowers f ON fb.flower_id = f.id
        WHERE fb.bouquet_id = :bouquetId
    """)
    suspend fun getAvailableBouquetCount(bouquetId: Int): Int
}
