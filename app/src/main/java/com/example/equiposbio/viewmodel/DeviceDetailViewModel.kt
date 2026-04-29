package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import com.example.equiposbio.model.BiomedicalDevice
import com.example.equiposbio.repository.DeviceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class DeviceDetailViewModel(private val repository: DeviceRepository = DeviceRepository()) : ViewModel() {
    private val _device = MutableStateFlow<BiomedicalDevice?>(null)
    val device: StateFlow<BiomedicalDevice?> = _device

    fun loadDevice(id: String) {
        _device.value = repository.getDeviceById(id)
    }
}