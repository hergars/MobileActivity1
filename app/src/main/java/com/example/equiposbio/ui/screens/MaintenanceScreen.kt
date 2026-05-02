package com.example.equiposbio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.equiposbio.data.local.database.EquiposDatabase
import com.example.equiposbio.data.local.repository.EquipoRepositoryImple
import com.example.equiposbio.data.local.repository.MaintenanceViewModelFactory
import com.example.equiposbio.data.model.DeviceStatus
import com.example.equiposbio.ui.components.CustomTextField
import com.example.equiposbio.viewmodel.MaintenanceViewModel
/**
 * Pantalla de registro de novedades y mantenimiento para equipos específicos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MaintenanceScreen(
    deviceId: Int,
    //viewModel: MaintenanceViewModel = viewModel(),
    viewModel: MaintenanceViewModel = run {
        val context = LocalContext.current
        val db = EquiposDatabase.getInstance(context)
        val repository = EquipoRepositoryImple(db.equipoDao())
        val factory = MaintenanceViewModelFactory(repository)
        viewModel(factory = factory)
    },
    onBackClick: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val deviceName by viewModel.deviceName.collectAsState()
    var report by remember { mutableStateOf("") }
    var selectedStatus by remember { mutableStateOf(DeviceStatus.OPERATIVO) }
    var expanded by remember { mutableStateOf(false) }

    LaunchedEffect(deviceId) {
        viewModel.loadDeviceName(deviceId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reportar Novedad") },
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Equipo: $deviceName",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(text = "Nuevo Estado:", style = MaterialTheme.typography.labelLarge)
            
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedStatus.name,
                    onValueChange = {},
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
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
                value = report,
                onValueChange = { report = it },
                label = "Descripción de la novedad/mantenimiento"
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    viewModel.saveMaintenance(deviceId.toString(), report, selectedStatus)
                    onSaveSuccess()
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = report.isNotBlank()
            ) {
                Text("GUARDAR REPORTE")
            }
        }
    }
}