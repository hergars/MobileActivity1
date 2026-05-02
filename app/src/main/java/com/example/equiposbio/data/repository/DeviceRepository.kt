package com.example.equiposbio.data.repository

import com.example.equiposbio.data.model.BiomedicalDevice
import com.example.equiposbio.data.model.DeviceStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

/**
 * Repositorio encargado de gestionar la fuente de datos de los equipos biomédicos.
 * Actualmente utiliza datos estáticos pero está preparado para
 * integrarse con una API Rest o base de datos SQLite.
 */

class DeviceRepository {
    // Simulando una fuente de datos con URLs de imágenes
    private val devices = listOf(
        BiomedicalDevice(
            1,"Desfibrilador", "Zoll", "M Series", DeviceStatus.OPERATIVO, "2023-10-15",
            "Desfibrilador externo bifásico.", 
            "https://www.insanexsl.es/wp-content/uploads/desfibrilador-mindray-beneheart-d6.jpg"
        ),
        BiomedicalDevice(
            2, "Monitor de Signos Vitales", "Philips", "Goldway", DeviceStatus.MANTENIMIENTO, "2023-08-20",
            "Monitor multiparámetros.",
            "https://www.buhlerpharma.net/sites/default/files/productos/2.-Monitor-de-signos-vitales.jpg"
        ),
        BiomedicalDevice(
            3, "Bomba de Infusión", "Baxter", "Flo-Gard", DeviceStatus.FALLA, "2023-05-10",
            "Bomba volumétrica.",
            "https://www.equiposmedicos.com.co/fotosproductos/macro_producto-bomba_de_infusion_promed_hk_100ii_-1596153200.png"
        )
    )

    fun getDevices(): Flow<List<BiomedicalDevice>> = flowOf(devices)
    
    //fun getDeviceById(id: String): BiomedicalDevice? = devices.find { it.id == id }
}