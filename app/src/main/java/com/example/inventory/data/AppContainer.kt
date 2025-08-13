package com.example.inventory.data

import android.content.Context
import androidx.room.Room
import kotlin.jvm.java

interface AppContainer{
    val itemsRepository:ItemsRepository
}


class AppDataContainer(private val context: Context) : AppContainer {

    // Build the database here
    private val database: InventoryDatabase by lazy {
        Room.databaseBuilder(
            context,
            InventoryDatabase::class.java,
            "my_database"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

    // Implement the repository
    override val itemsRepository: ItemsRepository by lazy {
        OfflineItemsRepository(database.itemDao())
    }
}
