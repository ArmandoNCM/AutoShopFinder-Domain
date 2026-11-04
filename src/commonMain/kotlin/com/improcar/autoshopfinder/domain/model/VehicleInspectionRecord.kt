package com.improcar.autoshopfinder.domain.model

data class VehicleInspectionRecord(
    val localId: Long,
    val vehicleId: Long,
    val issuedDateMillis: Long,
    val expirationDateMillis: Long,
    val annexUriOrPath: String?,
    val annexMimeType: String?,
)
