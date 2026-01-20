package com.grape31417.lasttime

import kotlinx.datetime.Instant

/**
 * Represents a recorded action with its timestamp
 */
data class ActionRecord(
    val actionName: String,
    val timestamp: Instant
)
