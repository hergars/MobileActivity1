package com.example.equiposbio.data.local.repository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.equiposbio.data.repository.EquipoRepositorio
import com.example.equiposbio.viewmodel.MaintenanceViewModel

class MaintenanceViewModelFactory (
    private val repository: EquipoRepositorio
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MaintenanceViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MaintenanceViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}