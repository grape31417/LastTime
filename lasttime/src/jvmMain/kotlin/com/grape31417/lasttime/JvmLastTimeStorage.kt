package com.grape31417.lasttime

import kotlinx.datetime.Instant
import java.io.File
import java.util.Properties

/**
 * JVM implementation of LastTimeStorage using Properties file
 */
class JvmLastTimeStorage(private val storageFile: File = File(System.getProperty("user.home"), ".lasttime.properties")) : LastTimeStorage {
    private val properties = Properties()
    
    init {
        if (storageFile.exists()) {
            storageFile.inputStream().use { properties.load(it) }
        }
    }
    
    private fun save() {
        storageFile.outputStream().use { properties.store(it, "LastTime Storage") }
    }
    
    override fun saveActionTime(actionName: String, timestamp: Instant) {
        properties.setProperty(actionName, timestamp.toEpochMilliseconds().toString())
        save()
    }
    
    override fun getLastActionTime(actionName: String): Instant? {
        val millis = properties.getProperty(actionName)?.toLongOrNull()
        return millis?.let { Instant.fromEpochMilliseconds(it) }
    }
    
    override fun getAllActions(): List<ActionRecord> {
        return properties.stringPropertyNames().mapNotNull { name ->
            getLastActionTime(name)?.let { ActionRecord(name, it) }
        }
    }
    
    override fun removeAction(actionName: String) {
        properties.remove(actionName)
        save()
    }
    
    override fun clearAll() {
        properties.clear()
        save()
    }
}

/**
 * Factory function to create LastTimeManager for JVM
 */
fun createLastTimeManager(storageFile: File? = null): LastTimeManager {
    return if (storageFile != null) {
        LastTimeManager(JvmLastTimeStorage(storageFile))
    } else {
        LastTimeManager(JvmLastTimeStorage())
    }
}
