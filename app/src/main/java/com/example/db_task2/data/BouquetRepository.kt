package com.example.db_task2.data

import android.content.Context
import androidx.core.content.edit
import com.example.db_task2.data.db.AppDatabase
import com.example.db_task2.data.db.entity.BouquetEntity
import com.example.db_task2.data.db.entity.FlowerBouquetEntity
import com.example.db_task2.data.db.entity.FlowerEntity


class BouquetRepository(context: Context) {
    private val database = AppDatabase.getDatabase(context)
    private val flowerDao = database.flowerDao()
    private val bouquetDao = database.bouquetDao()

    private val prefs = context.getSharedPreferences("flower_pref", Context.MODE_PRIVATE)

    suspend fun getAvailableBouquets(): List<BouquetEntity> {
        return bouquetDao.getAvailableBouquets()
    }

    suspend fun purchaseBouquet(bouquetId: Int): Boolean {
        return try {
            val bouquetFlowers = bouquetDao.getFlowersForBouquet(bouquetId)

            for (bouquetFlower in bouquetFlowers) {
                val flower = flowerDao.getFlowerById(bouquetFlower.flowerId)
                if (flower == null || flower.count < bouquetFlower.count) {
                    return false
                }
            }

            for (bouquetFlower in bouquetFlowers) {
                flowerDao.decreaseFlowerCount(
                    bouquetFlower.flowerId,
                    bouquetFlower.count
                )
            }

            val availableCount = bouquetDao.getAvailableBouquetCount(bouquetId)
            if (availableCount == 0) {
                bouquetDao.updateBouquetAvailability(bouquetId, false)
            }
            true
        } catch (_: Exception) {
            false
        }
    }

    suspend fun initializeIfFirstLaunch() {
        val isFirstLaunch = prefs.getBoolean("is_first_launch", true)
        if (!isFirstLaunch) return

        val flowers = listOf(
            FlowerEntity(1, "Белая роза", "white", 150.0),
            FlowerEntity(2, "Красная роза", "red", 200.0),
            FlowerEntity(3, "Тюльпан", "red", 100.0),
            FlowerEntity(4, "Тюльпан", "yellow", 90.0),
            FlowerEntity(5, "Орхидея", "purple", 300.0),
            FlowerEntity(6, "Ландыш", "white", 120.0),
            FlowerEntity(7, "Гербера", "orange", 110.0),
            FlowerEntity(8, "Пион", "pink", 250.0),
            FlowerEntity(9, "Хризантема", "white", 80.0),
            FlowerEntity(10, "Гипсофила", "white", 70.0)
        )
        flowerDao.insertFlowers(flowers)

        val bouquets = listOf(
            BouquetEntity(
                id = 1,
                price = 850.0,
            ),
            BouquetEntity(
                id = 2,
                price = 650.0
            ),
            BouquetEntity(
                id = 3,
                price = 1200.0
            )
        )
        bouquetDao.insertBouquets(bouquets)

        val bouquetCompositions = listOf(
            // 3 белые розы, 2 красные розы
            FlowerBouquetEntity(1, 1, 3),
            FlowerBouquetEntity(1, 2, 2),

            // 5 тюльпанов, 2 белые розы
            FlowerBouquetEntity(2, 3, 5),
            FlowerBouquetEntity(2, 1, 2),

            // 3 орхидеи, 2 пиона
            FlowerBouquetEntity(3, 5, 3),
            FlowerBouquetEntity(3, 8, 2)
        )

        bouquetDao.insertBouquetFlowers(bouquetCompositions)

        prefs.edit { putBoolean("is_first_launch", false) }
    }
}
