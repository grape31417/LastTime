#!/usr/bin/env kotlin

/**
 * Demo script showing how to use LastTime library
 * 
 * To run this demo:
 * 1. Build the project: ./gradlew build
 * 2. Run: kotlinc -cp lasttime/build/libs/lasttime-jvm-1.0.0.jar -script demo.kts
 */

import com.grape31417.lasttime.*
import java.io.File

println("=== LastTime Demo ===\n")

// Create a LastTimeManager with a custom storage file
val demoFile = File("/tmp/lasttime-demo.properties")
val manager = createLastTimeManager(demoFile)

// Clear any previous demo data
manager.clearAll()

println("1. Recording actions...")
manager.recordAction("user_login")
Thread.sleep(100)
manager.recordAction("page_view")
Thread.sleep(100)
manager.recordAction("button_click")
println("   ✓ Recorded 3 actions\n")

println("2. Querying last action times:")
val loginTime = manager.getLastActionTime("user_login")
val viewTime = manager.getLastActionTime("page_view")
val clickTime = manager.getLastActionTime("button_click")
println("   - user_login: $loginTime")
println("   - page_view: $viewTime")
println("   - button_click: $clickTime\n")

println("3. Listing all actions:")
val allActions = manager.getAllActions()
allActions.forEach { action ->
    println("   - ${action.actionName}: ${action.timestamp}")
}
println()

println("4. Checking if action exists:")
println("   - hasAction('user_login'): ${manager.hasAction("user_login")}")
println("   - hasAction('user_logout'): ${manager.hasAction("user_logout")}\n")

println("5. Removing an action:")
manager.removeAction("page_view")
println("   ✓ Removed 'page_view'")
println("   - Remaining actions: ${manager.getAllActions().size}\n")

println("6. Clearing all actions:")
manager.clearAll()
println("   ✓ All actions cleared")
println("   - Remaining actions: ${manager.getAllActions().size}\n")

println("=== Demo Complete ===")

// Cleanup
demoFile.delete()
