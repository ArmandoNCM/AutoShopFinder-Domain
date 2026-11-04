package com.improcar.autoshopfinder.domain.repository

import com.improcar.autoshopfinder.domain.model.PhoneChallengeStarted
import com.improcar.autoshopfinder.domain.model.UserDomainModel

interface UserProfileRepository {

    suspend fun getMe(): Result<UserDomainModel>

    suspend fun patchMe(displayName: String?, phoneE164: String?): Result<UserDomainModel>

    suspend fun startPhoneChallenge(phoneE164: String): Result<PhoneChallengeStarted>

    suspend fun verifyPhoneChallenge(challengeId: Long, code: String): Result<Unit>
}
