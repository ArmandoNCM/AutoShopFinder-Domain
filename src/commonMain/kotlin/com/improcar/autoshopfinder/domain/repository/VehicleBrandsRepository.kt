package com.improcar.autoshopfinder.domain.repository

import com.improcar.autoshopfinder.domain.model.BrandDomainModel

interface VehicleBrandsRepository {

    suspend fun listBrands(): Result<List<BrandDomainModel>>
}
