package com.grape31417.lasttime

import kotlinx.datetime.Instant

/**
 * JS implementation of LastTimeStorage using localStorage
 */
class JsLastTimeStorage : LastTimeStorage {
    private val prefix = "lasttime_"
    
    override fun saveActionTime(actionName: String, timestamp: Instant) {
        val key = prefix + actionName
        kotlinx.browser.localStorage.setItem(key, timestamp.toEpochMilliseconds().toString())
    }
    
    override fun getLastActionTime(actionName: String): Instant? {
        val key = prefix + actionName
        val millis = kotlinx.browser.localStorage.getItem(key)?.toLongOrNull()
        return millis?.let { Instant.fromEpochMilliseconds(it) }
    }
    
    override fun getAllActions(): List<ActionRecord> {
        val storage = kotlinx.browser.localStorage
        val actions = mutableListOf<ActionRecord>()
        for (i in 0 until storage.length) {
            val key = storage.key(i)
            if (key != null && key.startsWith(prefix)) {
                val actionName = key.substring(prefix.length)
                getLastActionTime(actionName)?.let {
                    actions.add(ActionRecord(actionName, it))
                }
            }
        }
        return actions
    }
    
    override fun removeAction(actionName: String) {
        val key = prefix + actionName
        kotlinx.browser.localStorage.removeItem(key)
    }
    
    override fun clearAll() {
        val storage = kotlinx.browser.localStorage
        val keysToRemove = mutableListOf<String>()
        for (i in 0 until storage.length) {
            val key = storage.key(i)
            if (key != null && key.startsWith(prefix)) {
                keysToRemove.add(key)
            }
        }
        keysToRemove.forEach { storage.removeItem(it) }
    }
}

/**
 * Factory function to create LastTimeManager for JS
 */
fun createLastTimeManager(): LastTimeManager {
    return LastTimeManager(JsLastTimeStorage())
}
