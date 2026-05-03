package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.equiposbio.data.model.BiomedicalDevice
import com.example.equiposbio.data.model.DeviceStatus
import com.example.equiposbio.data.repository.EquipoRepositorio
import kotlinx.coroutines.launch

class AddDeviceViewModel(private val repository: EquipoRepositorio) : ViewModel() {

    fun saveDevice(
        name: String,
        brand: String,
        model: String,
        status: DeviceStatus,
        lastMaintenance: String,
        specifications: String,
        imageUrl: String,
        onSuccess: () -> Unit
    ) {
        val device = BiomedicalDevice(
            id = null,
            name = name,
            brand = brand,
            model = model,
            status = status,
            lastMaintenance = lastMaintenance,
            specifications = specifications,
            imageUrl = imageUrl
        )

        viewModelScope.launch {
            repository.insertEquipo(device)
            onSuccess()
        }
    }
}