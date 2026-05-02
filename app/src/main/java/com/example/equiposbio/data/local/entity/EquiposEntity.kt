package com.example.equiposbio.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.equiposbio.data.model.DeviceStatus

@Entity(tableName = "EquiposBio")
data class EquiposEntity (
    @PrimaryKey (autoGenerate = true)val id: Int? = null,
    val name: String,
    val brand: String,
    val model: String,
    val status: DeviceStatus,
    val lastMaintenance: String,
    val specifications: String,
    val imageUrl: String
){

}