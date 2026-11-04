package com.improcar.autoshopfinder.domain.model

data class TowTruckRequestDomainModel(
    val id: Long,
    val vehicleId: Long,
    val status: String,
    val pickupLatitude: Double,
    val pickupLongitude: Double,
    val requestPhoneE164: String,
)
