package com.example.review

import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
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
        if (pathUserId != authenticatedUserId) {
            throw ResponseStatusException(HttpStatus.FORBIDDEN, "cannot update another user's preferences")
        }

        val topic = parseTopic(request.topic)
        val saved = Preference(pathUserId, topic, request.enabled, Instant.now())
        preferences[pathUserId to topic] = saved
        return saved.toResponse()
    }

    fun isEnabled(userId: String, topicName: String): Boolean {
        val topic = parseTopic(topicName)
        return preferences[userId to topic]?.enabled ?: false
    }

    private fun parseTopic(topic: String): PreferenceTopic =
        try {
            PreferenceTopic.valueOf(topic.trim().uppercase())
        } catch (_: IllegalArgumentException) {
            throw ResponseStatusException(HttpStatus.BAD_REQUEST, "unknown preference topic")
        }
}
