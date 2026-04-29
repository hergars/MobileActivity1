package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.equiposbio.model.BiomedicalDevice
import com.example.equiposbio.repository.DeviceRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InventoryViewModel(private val repository: DeviceRepository = DeviceRepository()) : ViewModel() {
    private val _devices = MutableStateFlow<List<BiomedicalDevice>>(emptyList())
    val devices: StateFlow<List<BiomedicalDevice>> = _devices

    init {
        loadDevices()
    }

    private fun loadDevices() {
        viewModelScope.launch {
            repository.getDevices().collect {
                _devices.value = it
            }
        }
    }
}