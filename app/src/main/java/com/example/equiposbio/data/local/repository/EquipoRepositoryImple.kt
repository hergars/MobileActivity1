package com.example.equiposbio.data.local.repository

import com.example.equiposbio.data.local.dao.EquiposDao
import com.example.equiposbio.data.local.mapper.toDomain
import com.example.equiposbio.data.local.mapper.toEntity
import com.example.equiposbio.data.model.BiomedicalDevice
import com.example.equiposbio.data.repository.EquipoRepositorio
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EquipoRepositoryImple(private val equipoDao: EquiposDao): EquipoRepositorio {

    override fun getAllEquipos(): Flow<List<BiomedicalDevice>> {
        return  equipoDao.getAllEquipos().map{
            list -> list.map{it.toDomain()}
        }
    }

    override fun getAllEquiposOrderByNombre(): Flow<List<BiomedicalDevice>> {
        return equipoDao.getAllEquiposOrderByNombre().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getEquipoById(id: Int): BiomedicalDevice {
        return equipoDao.getEquipoById(id).toDomain()
    }

    /*override fun getAllEquiposOrderByNombre(): Flow<List<BiomedicalDevice>> {
    }

    override suspend fun getEquipoById(id: Int): BiomedicalDevice {
    }*/

    override suspend fun insertEquipo(equipo: BiomedicalDevice) {
        return  equipoDao.insertEquipo(equipo.toEntity())
    }

    override suspend fun updateEquipo(equipo: BiomedicalDevice) {
        return  equipoDao.updateEquipo(equipo.toEntity())
    }

    override suspend fun deleteEquipo(equipo: BiomedicalDevice) {
        return  equipoDao.deleteEquipo(equipo.toEntity())
    }
}
