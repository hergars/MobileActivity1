package com.example.equiposbio.data.local.mapper

import com.example.equiposbio.data.local.entity.EquiposEntity
import com.example.equiposbio.data.model.BiomedicalDevice
import com.example.equiposbio.data.model.DeviceStatus

fun EquiposEntity.toDomain(): BiomedicalDevice = BiomedicalDevice(
    id = id,
    name = name,
    brand = brand,
    model = model,
    status = status,//DeviceStatus.fromInt(status),
    lastMaintenance = lastMaintenance,
    specifications = specifications,
    imageUrl = imageUrl
)

fun BiomedicalDevice.toEntity(): EquiposEntity = EquiposEntity(
    id = id,
    name = name,
    brand = brand,
    model = model,
    status = status,//DeviceStatus.fromInt(status),
    lastMaintenance = lastMaintenance,
    specifications = specifications,
    imageUrl = imageUrl
)