package com.example.equiposbio.data.local.repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.equiposbio.data.repository.EquipoRepositorio
import com.example.equiposbio.viewmodel.AddDeviceViewModel

class AddDeviceViewModelFactory(private val repository: EquipoRepositorio) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddDeviceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddDeviceViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}