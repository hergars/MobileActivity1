package com.example.equiposbio.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.equiposbio.data.local.dao.EquiposDao
import com.example.equiposbio.data.local.entity.EquiposEntity

@Database(
    entities = [EquiposEntity::class],
    version = 1
)

abstract  class EquiposDatabase : RoomDatabase(){
    abstract fun equipoDao(): EquiposDao

    // Creacion de la instancia estatica para generar una
    // nueva BBDD

    companion object{
        @Volatile
        private var instance: EquiposDatabase ?= null

        fun getInstance(context: Context): EquiposDatabase{
            return instance ?: synchronized(this){
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    EquiposDatabase::class.java,
                    "Equiposbiomedicos.db",
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}