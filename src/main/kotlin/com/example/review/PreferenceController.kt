package com.example.review

import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users/{userId}/preferences")
class PreferenceController(
    private val preferenceService: PreferenceService,
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @PutMapping
    fun updatePreference(
        @PathVariable userId: String,
        @RequestHeader("X-User-Id") authenticatedUserId: String,
        @RequestBody request: PreferenceUpdateRequest,
    ): PreferenceResponse {
        logger.info("Updating preference for path user {} as {} with {}", userId, authenticatedUserId, request)
        return preferenceService.updatePreference(userId, authenticatedUserId, request)
    }

    @GetMapping("/{topic}/enabled")
    fun isEnabled(
        @PathVariable userId: String,
        @PathVariable topic: String,
    ): Boolean = preferenceService.isEnabled(userId, topic)
}
