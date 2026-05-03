package com.example.equiposbio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.equiposbio.data.local.database.EquiposDatabase
import com.example.equiposbio.data.local.repository.AddDeviceViewModelFactory
import com.example.equiposbio.data.local.repository.EquipoRepositoryImple
import com.example.equiposbio.data.model.DeviceStatus
import com.example.equiposbio.ui.components.CustomTextField
import com.example.equiposbio.viewmodel.AddDeviceViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDeviceScreen(
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: AddDeviceViewModel = viewModel(
        factory = AddDeviceViewModelFactory(EquipoRepositoryImple(EquiposDatabase.getInstance(context).equipoDao()))
    )

    var name by remember { mutableStateOf("") }
    var brand by remember { mutableStateOf("") }
    var model by remember { mutableStateOf("") }
    var lastMaintenance by remember { mutableStateOf("") }
    var specifications by remember { mutableStateOf("") }
    var imageUrl by remember { mutableStateOf("") }
    var selectedStatus by remember { mutableStateOf(DeviceStatus.OPERATIVO) }
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Nuevo Equipo") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CustomTextField(value = name, onValueChange = { name = it }, label = "Nombre del Equipo")
            CustomTextField(value = brand, onValueChange = { brand = it }, label = "Marca")
            CustomTextField(value = model, onValueChange = { model = it }, label = "Modelo")
            CustomTextField(value = lastMaintenance, onValueChange = { lastMaintenance = it }, label = "Último Mantenimiento (AAAA-MM-DD)")
            CustomTextField(value = imageUrl, onValueChange = { imageUrl = it }, label = "URL de la Imagen")
            
            Text(text = "Estado Inicial:", style = MaterialTheme.typography.labelLarge)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedStatus.name,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable).fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    DeviceStatus.entries.forEach { status ->
                        DropdownMenuItem(
                            text = { Text(status.name) },
                            onClick = {
                                selectedStatus = status
                                expanded = false
                            }
                        )
                    }
                }
            }

            CustomTextField(
                value = specifications,
                onValueChange = { specifications = it },
                label = "Especificaciones Técnicas"
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.saveDevice(
                        name, brand, model, selectedStatus, lastMaintenance, specifications, imageUrl
                    ) {
                        onSaveSuccess()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = name.isNotBlank() && brand.isNotBlank() && model.isNotBlank()
            ) {
                Text("GUARDAR EQUIPO")
            }
        }
    }
}