package com.example.equiposbio.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Build
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.equiposbio.data.local.database.EquiposDatabase
import com.example.equiposbio.data.local.repository.DeviceDetailViewModelFactory
import com.example.equiposbio.data.local.repository.EquipoRepositoryImple
import com.example.equiposbio.ui.components.DeviceStatusBadge
import com.example.equiposbio.viewmodel.DeviceDetailViewModel

/**
 * Pantalla de visualización detallada de un equipo biomédico específico.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceDetailScreen(
    deviceId: String,
    //viewModel: DeviceDetailViewModel = viewModel(),
    onBackClick: () -> Unit,
    onMaintenanceClick: (String) -> Unit
) {

    val context = LocalContext.current
    val db = EquiposDatabase.getInstance(context)

    val repository = EquipoRepositoryImple(db.equipoDao())
    val factory = DeviceDetailViewModelFactory(repository)

    val viewModel: DeviceDetailViewModel = viewModel(factory = factory)

    // Se utiliza .value directamente para evitar problemas con el delegado 'by' en algunas versiones
    val deviceState = viewModel.device.collectAsState()
    val device = deviceState.value

    LaunchedEffect(deviceId) {
        deviceId.toIntOrNull()?.let { id ->
            viewModel.loadDevice(id)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalle del Equipo") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }/*,
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onMaintenanceClick(deviceId) },
                icon = { Icon(Icons.Default.Build, contentDescription = null) },
                text = { Text("Registrar Mantenimiento") }
            )
        }*/
    ) { padding ->
        device?.let { item ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
            ) {
                AsyncImage(
                    model = item.imageUrl,
                    contentDescription = item.name,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .padding(bottom = 16.dp),
                    contentScale = ContentScale.Crop
                )

                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.name,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        DeviceStatusBadge(status = item.status)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    DetailItem(label = "Marca", value = item.brand)
                    DetailItem(label = "Modelo", value = item.model)
                    DetailItem(label = "Último Mantenimiento", value = item.lastMaintenance)
                    
                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Text(text = "Especificaciones Técnicas", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(
                        text = item.specifications, 
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(top = 8.dp, bottom = 80.dp)
                    )
                }
            }
        } ?: Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
    }
}

@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(text = label, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Text(text = value, style = MaterialTheme.typography.bodyLarge)
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp))
    }
}
