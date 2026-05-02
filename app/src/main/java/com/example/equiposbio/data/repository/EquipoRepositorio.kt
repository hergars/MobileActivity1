package com.example.equiposbio.data.repository


import com.example.equiposbio.data.model.BiomedicalDevice
import kotlinx.coroutines.flow.Flow

interface EquipoRepositorio {

    fun getAllEquipos(): Flow<List<BiomedicalDevice>>

    fun getAllEquiposOrderByNombre(): Flow<List<BiomedicalDevice>>

    suspend fun getEquipoById(id:Int): BiomedicalDevice

    suspend fun insertEquipo(equipo: BiomedicalDevice)

    suspend fun updateEquipo(equipo: BiomedicalDevice)

    suspend fun deleteEquipo(equipo: BiomedicalDevice)
}