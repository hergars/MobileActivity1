package com.example.equiposbio.model

/**
 * Define los estados técnicos posibles en los que se puede encontrar
 * un equipo biomédico dentro del inventario.
 */
enum class DeviceStatus {
    OPERATIVO, MANTENIMIENTO, FALLA
}

/**
 * Clase de datos que representa un Equipo Biomédico.
 * @param id Identificador único del equipo.
 *
 */
data class BiomedicalDevice(
    val id: String,
    val name: String,
    val brand: String,
    val model: String,
    val status: DeviceStatus,
    val lastMaintenance: String,
    val specifications: String,
    val imageUrl: String
)