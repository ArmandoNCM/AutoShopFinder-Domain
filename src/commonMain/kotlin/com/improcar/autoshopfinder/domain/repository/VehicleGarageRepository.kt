package com.improcar.autoshopfinder.domain.repository

import com.improcar.autoshopfinder.domain.model.VehicleDomainModel
import com.improcar.autoshopfinder.domain.model.VehicleType

interface VehicleGarageRepository {

    suspend fun listVehicles(): Result<List<VehicleDomainModel>>

    suspend fun getVehicle(id: Long): Result<VehicleDomainModel>

    suspend fun createVehicle(
        brandId: String,
        modelName: String,
        modelYear: Int,
        vehicleType: VehicleType,
        licensePlate: String,
        vin: String?,
        engineSerial: String?,
    ): Result<VehicleDomainModel>

    suspend fun updateVehicle(
        id: Long,
        brandId: String?,
        modelName: String?,
        modelYear: Int?,
        vehicleType: VehicleType?,
        licensePlate: String?,
        vin: String?,
        engineSerial: String?,
    ): Result<VehicleDomainModel>

    suspend fun deleteVehicle(id: Long): Result<Unit>
}
