package com.example.review

import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class PreferenceServiceTest {
    private val service = PreferenceService()

    @Test
    fun `updates own preference`() {
        service.updatePreference(
            pathUserId = "user-123",
            authenticatedUserId = "user-123",
            request = PreferenceUpdateRequest("product_updates", true),
        )

        assertTrue(service.isEnabled("user-123", "PRODUCT_UPDATES"))
    }
}
