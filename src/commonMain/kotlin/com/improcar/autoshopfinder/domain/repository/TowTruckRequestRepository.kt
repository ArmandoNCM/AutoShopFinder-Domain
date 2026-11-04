package com.improcar.autoshopfinder.domain.repository

import com.improcar.autoshopfinder.domain.model.TowTruckRequestDomainModel

interface TowTruckRequestRepository {

    suspend fun createRequest(
        vehicleId: Long,
        pickupLatitude: Double,
        pickupLongitude: Double,
        requestPhoneE164: String,
    ): Result<TowTruckRequestDomainModel>
}
