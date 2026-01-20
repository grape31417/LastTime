package com.grape31417.lasttime

import kotlinx.datetime.Instant

/**
 * Interface for platform-specific storage implementation
 */
interface LastTimeStorage {
    /**
     * Save the timestamp for an action
     */
    fun saveActionTime(actionName: String, timestamp: Instant)
    
    /**
     * Get the last timestamp for an action
     */
    fun getLastActionTime(actionName: String): Instant?
    
    /**
     * Get all recorded actions
     */
    fun getAllActions(): List<ActionRecord>
    
    /**
     * Remove a specific action record
     */
    fun removeAction(actionName: String)
    
    /**
     * Clear all action records
     */
    fun clearAll()
}
