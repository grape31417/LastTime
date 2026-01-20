# LastTime

試做型KMP跨平台專案

## 專案說明 (Project Description)

這是一個使用 Kotlin Multiplatform (KMP) 開發的跨平台函式庫，主要功能為記錄某種動作的上一次時間。

This is a Kotlin Multiplatform (KMP) library for tracking and recording the last time of certain actions.

## 功能特點 (Features)

- ✅ 記錄動作的最後發生時間
- ✅ 查詢特定動作的最後時間
- ✅ 列出所有已記錄的動作
- ✅ 移除特定動作記錄
- ✅ 清除所有記錄
- ✅ 跨平台支援 (JVM, JS)

## 支援平台 (Supported Platforms)

- JVM (Java/Kotlin)
- JavaScript (Browser, Node.js)

## 使用方式 (Usage)

### JVM

```kotlin
import com.grape31417.lasttime.*
import java.io.File

// 建立 LastTimeManager 實例
val manager = createLastTimeManager()

// 記錄動作
manager.recordAction("login")
manager.recordAction("purchase")

// 查詢最後時間
val lastLogin = manager.getLastActionTime("login")
println("Last login: $lastLogin")

// 檢查動作是否存在
if (manager.hasAction("purchase")) {
    println("User has purchased before")
}

// 列出所有動作
val allActions = manager.getAllActions()
allActions.forEach { action ->
    println("${action.actionName}: ${action.timestamp}")
}

// 移除特定動作
manager.removeAction("login")

// 清除所有記錄
manager.clearAll()
```

### JavaScript (Browser)

```kotlin
import com.grape31417.lasttime.*

// 建立 LastTimeManager 實例
val manager = createLastTimeManager()

// 使用方式與 JVM 相同
manager.recordAction("page_view")
val lastView = manager.getLastActionTime("page_view")
```

## 建置專案 (Build)

```bash
# 建置所有平台
./gradlew build

# 執行測試
./gradlew test

# 只建置 JVM
./gradlew jvmJar

# 只建置 JS
./gradlew jsJar
```

## 測試 (Testing)

專案包含完整的單元測試，涵蓋核心功能。執行測試：

```bash
./gradlew test
```

## 專案結構 (Project Structure)

```
lasttime/
├── src/
│   ├── commonMain/     # 共用程式碼
│   │   └── kotlin/
│   │       ├── ActionRecord.kt      # 動作記錄資料類別
│   │       ├── LastTimeStorage.kt   # 儲存介面
│   │       └── LastTimeManager.kt   # 主要 API
│   ├── commonTest/     # 共用測試
│   ├── jvmMain/        # JVM 特定實作
│   │   └── kotlin/
│   │       └── JvmLastTimeStorage.kt
│   └── jsMain/         # JavaScript 特定實作
│       └── kotlin/
│           └── JsLastTimeStorage.kt
```

## 技術架構 (Architecture)

- **commonMain**: 定義共用介面和業務邏輯
- **Platform-specific**: 各平台實作儲存機制
  - JVM: 使用 Properties 檔案
  - JS: 使用 localStorage

## 開發環境 (Development)

- Kotlin 1.9.20
- Gradle 8.4
- kotlinx.datetime 0.4.1

## 授權 (License)

See LICENSE file for details.

