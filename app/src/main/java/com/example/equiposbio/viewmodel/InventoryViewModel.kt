package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.equiposbio.data.local.dao.EquiposDao
import com.example.equiposbio.data.local.entity.EquiposEntity
import com.example.equiposbio.data.local.repository.EquipoRepositoryImple
import com.example.equiposbio.data.model.BiomedicalDevice
import com.example.equiposbio.data.model.DeviceStatus
import com.example.equiposbio.data.repository.EquipoRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

val sampledevices = listOf(
    BiomedicalDevice(
        null, "Desfibrilador", "Zoll", "M Series", DeviceStatus.OPERATIVO, "2023-10-15",
        "Desfibrilador externo bifásico.",
        "https://www.insanexsl.es/wp-content/uploads/desfibrilador-mindray-beneheart-d6.jpg"
    ),
    BiomedicalDevice(
        null, "Monitor de Signos Vitales", "Philips", "Goldway", DeviceStatus.MANTENIMIENTO, "2023-08-20",
        "Monitor multiparámetros.",
        "https://www.buhlerpharma.net/sites/default/files/productos/2.-Monitor-de-signos-vitales.jpg"
    ),
    BiomedicalDevice(
        null, "Bomba de Infusión", "Baxter", "Flo-Gard", DeviceStatus.FALLA, "2023-05-10",
        "Bomba volumétrica.",
        "https://www.equiposmedicos.com.co/fotosproductos/macro_producto-bomba_de_infusion_promed_hk_100ii_-1596153200.png"
    )
)
class InventoryViewModel(val equipoRepository: EquipoRepositorio/*private val repository: DeviceRepository = DeviceRepository()*/) : ViewModel() {
    private val _devicesload = MutableStateFlow<List<BiomedicalDevice>>(emptyList())
    val devices: StateFlow<List<BiomedicalDevice>> = equipoRepository.getAllEquipos()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        loadDevices()
    }

    private fun loadDevices() {
        _devicesload.value = sampledevices
        val  equipoBio = BiomedicalDevice(null, "Mesa de Cirugia", "Triden BenQ", "Dr. Max 700S", DeviceStatus.OPERATIVO, "2025-04-20",
            "Mesa con movimientos para cirugia",
            "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTrf48uiCTEiDbOpdU3ogaz-3o4fpc_f4x9vg&s")

        /*viewModelScope.launch {
            equipoRepository.insertEquipo(equipoBio)
        }*/

        /*viewModelScope.launch {
            EquipoRepositorio.getDevices().collect {
                _devicesload.value = it
            }
        }*/
    }

    // Dentro de InventoryViewModel
    fun deleteDevice(device: BiomedicalDevice) {
        viewModelScope.launch {
            equipoRepository.deleteEquipo(device)
        }
    }
}