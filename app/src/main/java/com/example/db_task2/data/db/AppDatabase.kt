package com.example.db_task2.data.db

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.db_task2.data.db.dao.BouquetDao
import com.example.db_task2.data.db.dao.FlowerDao
import com.example.db_task2.data.db.entity.BouquetEntity
import com.example.db_task2.data.db.entity.FlowerBouquetEntity
import com.example.db_task2.data.db.entity.FlowerEntity

@Database(
    version = 2,
    entities = [
        FlowerEntity::class,
        BouquetEntity::class,
        FlowerBouquetEntity::class,
    ],
    exportSchema = true,
    autoMigrations = [
        AutoMigration(from = 1, to = 2)
    ]
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun flowerDao(): FlowerDao
    abstract fun bouquetDao(): BouquetDao

    companion object {
        private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return instance ?: Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "flower_database"
            )
                .build()
                .also { instance = it }
        }
    }
}
