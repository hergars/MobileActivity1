package com.example.equiposbio.data.local.repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.equiposbio.data.repository.EquipoRepositorio
import com.example.equiposbio.viewmodel.DeviceDetailViewModel

class DeviceDetailViewModelFactory (
    private val repository: EquipoRepositorio
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DeviceDetailViewModel::class.java)) {
            return DeviceDetailViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel")
    }
}