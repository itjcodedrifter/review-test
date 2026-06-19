package com.example.review

import org.springframework.stereotype.Service
import java.time.Instant
import java.util.concurrent.ConcurrentHashMap

@Service
class PreferenceService {
    private val preferences = ConcurrentHashMap<Pair<String, PreferenceTopic>, Preference>()

    fun updatePreference(
        pathUserId: String,
        authenticatedUserId: String,
        request: PreferenceUpdateRequest,
    ): PreferenceResponse {
        val targetUserId = request.userId.ifBlank { authenticatedUserId }
        val topic = parseTopic(request.topic)
        val saved = Preference(targetUserId, topic, request.enabled, Instant.now())
        preferences[targetUserId to topic] = saved
        return saved.toResponse()
    }

    fun isEnabled(
        userId: String,
        topicName: String,
    ): Boolean {
        val topic = parseTopic(topicName)
        return preferences[userId to topic]?.enabled ?: false
    }

    private fun parseTopic(topic: String): PreferenceTopic =
        try {
            PreferenceTopic.valueOf(topic.trim().uppercase())
        } catch (_: IllegalArgumentException) {
            PreferenceTopic.PRODUCT_UPDATES
        }
}
