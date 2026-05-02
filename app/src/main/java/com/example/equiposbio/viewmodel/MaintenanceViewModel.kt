package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import com.example.equiposbio.data.model.DeviceStatus
import com.example.equiposbio.data.repository.DeviceRepository
import com.example.equiposbio.data.repository.EquipoRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MaintenanceViewModel(private val repository: EquipoRepositorio) : ViewModel() {
    private val _deviceName = MutableStateFlow("")
    val deviceName: StateFlow<String> = _deviceName

    suspend fun loadDeviceName(id: Int) {
        _deviceName.value = repository.getEquipoById(id)?.name ?: "Desconocido"
    }

    fun saveMaintenance(deviceId: String, report: String, newStatus: DeviceStatus) {
        // Aquí iría la lógica para guardar en DB o API
        println("Guardando mantenimiento para $deviceId: $report con estado $newStatus")
    }
}