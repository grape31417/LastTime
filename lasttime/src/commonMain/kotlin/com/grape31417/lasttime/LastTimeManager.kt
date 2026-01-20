package com.grape31417.lasttime

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant

/**
 * Main API for managing last action times
 */
class LastTimeManager(private val storage: LastTimeStorage) {
    
    /**
     * Record that an action occurred now
     */
    fun recordAction(actionName: String) {
        val now = Clock.System.now()
        storage.saveActionTime(actionName, now)
    }
    
    /**
     * Record that an action occurred at a specific time
     */
    fun recordAction(actionName: String, timestamp: Instant) {
        storage.saveActionTime(actionName, timestamp)
    }
    
    /**
     * Get the last time an action occurred
     */
    fun getLastActionTime(actionName: String): Instant? {
        return storage.getLastActionTime(actionName)
    }
    
    /**
     * Get all recorded actions
     */
    fun getAllActions(): List<ActionRecord> {
        return storage.getAllActions()
    }
    
    /**
     * Remove a specific action record
     */
    fun removeAction(actionName: String) {
        storage.removeAction(actionName)
    }
    
    /**
     * Clear all action records
     */
    fun clearAll() {
        storage.clearAll()
    }
    
    /**
     * Check if an action has been recorded
     */
    fun hasAction(actionName: String): Boolean {
        return storage.getLastActionTime(actionName) != null
    }
}
