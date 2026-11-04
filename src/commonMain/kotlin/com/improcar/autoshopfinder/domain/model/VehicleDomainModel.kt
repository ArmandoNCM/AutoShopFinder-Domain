package com.improcar.autoshopfinder.domain.model

data class VehicleDomainModel(
    val id: Long,
    val brandId: String,
    val brandName: String?,
    val modelName: String,
    val modelYear: Int,
    val vehicleType: VehicleType,
    val licensePlate: String,
    val vin: String?,
    val engineSerial: String?,
)
