package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import com.example.equiposbio.model.DeviceStatus
import com.example.equiposbio.repository.DeviceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class MaintenanceViewModel(private val repository: DeviceRepository = DeviceRepository()) : ViewModel() {
    private val _deviceName = MutableStateFlow("")
    val deviceName: StateFlow<String> = _deviceName

    fun loadDeviceName(id: String) {
        _deviceName.value = repository.getDeviceById(id)?.name ?: "Desconocido"
    }

    fun saveMaintenance(deviceId: String, report: String, newStatus: DeviceStatus) {
        // Aquí iría la lógica para guardar en DB o API
        println("Guardando mantenimiento para $deviceId: $report con estado $newStatus")
    }
}