package com.example.dailyainews.data.local.dto

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class StoredUserDto(
    val username: String,
    val passwordHash: String,
    val salt: String,
    val age: Int,
    val gender: String,
)

@JsonClass(generateAdapter = true)
data class StoredUsersEnvelopeDto(
    val users: List<StoredUserDto> = emptyList(),
)
