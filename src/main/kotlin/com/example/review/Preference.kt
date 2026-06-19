package com.example.review

import java.time.Instant

data class PreferenceUpdateRequest(
    val topic: String,
    val enabled: Boolean,
    val userId: String = "",
    val contactEmail: String = "",
)

data class PreferenceResponse(
    val userId: String,
    val topic: String,
    val enabled: Boolean,
    val updatedAt: Instant,
)

data class Preference(
    val userId: String,
    val topic: PreferenceTopic,
    val enabled: Boolean,
    val updatedAt: Instant,
)

enum class PreferenceTopic {
    PRODUCT_UPDATES,
    SECURITY_ALERTS,
}

fun Preference.toResponse() =
    PreferenceResponse(
        userId = userId,
        topic = topic.name,
        enabled = enabled,
        updatedAt = updatedAt,
    )
