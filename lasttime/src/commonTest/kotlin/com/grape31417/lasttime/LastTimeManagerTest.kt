package com.grape31417.lasttime

import kotlinx.datetime.Clock
import kotlinx.datetime.Instant
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue

/**
 * In-memory implementation for testing
 */
class InMemoryLastTimeStorage : LastTimeStorage {
    private val storage = mutableMapOf<String, Instant>()
    
    override fun saveActionTime(actionName: String, timestamp: Instant) {
        storage[actionName] = timestamp
    }
    
    override fun getLastActionTime(actionName: String): Instant? {
        return storage[actionName]
    }
    
    override fun getAllActions(): List<ActionRecord> {
        return storage.map { ActionRecord(it.key, it.value) }
    }
    
    override fun removeAction(actionName: String) {
        storage.remove(actionName)
    }
    
    override fun clearAll() {
        storage.clear()
    }
}

class LastTimeManagerTest {
    
    @Test
    fun testRecordAndRetrieveAction() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        manager.recordAction("test_action")
        
        val lastTime = manager.getLastActionTime("test_action")
        assertNotNull(lastTime)
    }
    
    @Test
    fun testRecordActionWithSpecificTime() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        val specificTime = Instant.fromEpochMilliseconds(1000000L)
        manager.recordAction("test_action", specificTime)
        
        val lastTime = manager.getLastActionTime("test_action")
        assertEquals(specificTime, lastTime)
    }
    
    @Test
    fun testHasAction() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        assertFalse(manager.hasAction("test_action"))
        
        manager.recordAction("test_action")
        
        assertTrue(manager.hasAction("test_action"))
    }
    
    @Test
    fun testGetAllActions() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        manager.recordAction("action1")
        manager.recordAction("action2")
        manager.recordAction("action3")
        
        val allActions = manager.getAllActions()
        assertEquals(3, allActions.size)
    }
    
    @Test
    fun testRemoveAction() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        manager.recordAction("test_action")
        assertTrue(manager.hasAction("test_action"))
        
        manager.removeAction("test_action")
        assertFalse(manager.hasAction("test_action"))
    }
    
    @Test
    fun testClearAll() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        manager.recordAction("action1")
        manager.recordAction("action2")
        assertEquals(2, manager.getAllActions().size)
        
        manager.clearAll()
        assertEquals(0, manager.getAllActions().size)
    }
    
    @Test
    fun testNonExistentAction() {
        val storage = InMemoryLastTimeStorage()
        val manager = LastTimeManager(storage)
        
        val lastTime = manager.getLastActionTime("non_existent")
        assertNull(lastTime)
    }
}
