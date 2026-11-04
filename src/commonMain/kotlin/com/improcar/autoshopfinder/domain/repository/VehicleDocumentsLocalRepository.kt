package com.improcar.autoshopfinder.domain.repository

import com.improcar.autoshopfinder.domain.model.VehicleInspectionRecord
import com.improcar.autoshopfinder.domain.model.VehicleInsuranceRecord
import kotlinx.coroutines.flow.Flow

interface VehicleDocumentsLocalRepository {

    fun inspectionFlow(vehicleId: Long): Flow<List<VehicleInspectionRecord>>

    fun insuranceFlow(vehicleId: Long): Flow<List<VehicleInsuranceRecord>>

    suspend fun addInspection(
        vehicleId: Long,
        issuedDateMillis: Long,
        expirationDateMillis: Long,
        annexUriOrPath: String?,
        annexMimeType: String?,
    ): Long

    suspend fun addInsurance(
        vehicleId: Long,
        issuedDateMillis: Long,
        validityStartMillis: Long,
        expirationDateMillis: Long,
        policyId: String?,
        annexUriOrPath: String?,
        annexMimeType: String?,
    ): Long

    suspend fun deleteInspection(localId: Long)

    suspend fun deleteInsurance(localId: Long)
}
