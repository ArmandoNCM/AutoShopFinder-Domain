package com.improcar.autoshopfinder.domain.model

data class UserDomainModel(
    val id: Long,
    val displayName: String?,
    val email: String?,
    val phoneE164: String?,
    val phoneVerifiedAtIso: String?,
    val hasGoogle: Boolean,
    val hasApple: Boolean,
)
