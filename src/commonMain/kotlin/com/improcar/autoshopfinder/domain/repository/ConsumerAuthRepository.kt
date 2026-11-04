package com.improcar.autoshopfinder.domain.repository

import com.improcar.autoshopfinder.domain.model.UserDomainModel
import kotlinx.coroutines.flow.Flow

interface ConsumerAuthRepository {

    val signedIn: Flow<Boolean>

    suspend fun signInWithGoogleIdToken(idToken: String): Result<UserDomainModel>

    suspend fun signOut()

    suspend fun refreshCurrentUser(): Result<UserDomainModel>
}
