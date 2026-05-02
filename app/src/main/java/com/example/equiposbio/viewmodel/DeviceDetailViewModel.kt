package com.example.equiposbio.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.equiposbio.data.model.BiomedicalDevice
import com.example.equiposbio.data.repository.EquipoRepositorio
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DeviceDetailViewModel(val repository: EquipoRepositorio) : ViewModel() {
    private val _device = MutableStateFlow<BiomedicalDevice?>(null)
    val device: StateFlow<BiomedicalDevice?> = _device.asStateFlow()

    fun loadDevice(id: Int) {
        viewModelScope.launch {
            _device.value = repository.getEquipoById(id)
        }
    }
}
