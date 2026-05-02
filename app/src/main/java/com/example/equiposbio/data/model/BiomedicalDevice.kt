package com.example.equiposbio.data.model

/**
 * Define los estados técnicos posibles en los que se puede encontrar
 * un equipo biomédico dentro del inventario.
 */
enum class DeviceStatus(val status: Int) {
    OPERATIVO(1), MANTENIMIENTO(2), FALLA(3);

    companion object {
        fun fromInt(status: Int) : DeviceStatus{
            return entries.find {it.status == status} ?: OPERATIVO
        }
    }
}

/**
 * Clase de datos que representa un Equipo Biomédico.
 * @param id Identificador único del equipo.
 *
 */
data class BiomedicalDevice(
    val id: Int?,
    val name: String,
    val brand: String,
    val model: String,
    val status: DeviceStatus,
    val lastMaintenance: String,
    val specifications: String,
    val imageUrl: String
)