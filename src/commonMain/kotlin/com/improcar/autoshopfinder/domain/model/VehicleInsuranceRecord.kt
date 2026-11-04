package com.improcar.autoshopfinder.domain.model

data class VehicleInsuranceRecord(
    val localId: Long,
    val vehicleId: Long,
    val issuedDateMillis: Long,
    val validityStartMillis: Long,
    val expirationDateMillis: Long,
    val policyId: String?,
    val annexUriOrPath: String?,
    val annexMimeType: String?,
)
