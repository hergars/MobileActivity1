package com.example.equiposbio.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.equiposbio.data.model.DeviceStatus

/**
 * Componente de interfaz reutilizable que muestra visualmente el estado de un equipo.
  * cambia dinámicamente según el valor de [DeviceStatus].
 * - Verde: Operativo.
 * - Naranja: Mantenimiento.
 * - Rojo: Falla.
 */
@Composable
fun DeviceStatusBadge(status: DeviceStatus) {
    val color = when (status) {
        DeviceStatus.OPERATIVO -> Color(0xFF4CAF50)
        DeviceStatus.MANTENIMIENTO -> Color(0xFFFF9800)
        DeviceStatus.FALLA -> Color(0xFFF44336)
    }

    AssistChip(
        onClick = { },
        label = { Text(status.name, color = Color.White) },
        colors = AssistChipDefaults.assistChipColors(containerColor = color),
        border = null,
        modifier = Modifier.padding(4.dp)
    )
}