# Kotlin Multiplatform Counter Demo

## 简介

跨平台计数器演示，点击按钮数字加一。使用 Kotlin + Compose Multiplatform。

## 支持平台

| 平台 | 状态 | UI 框架 |
|------|------|---------|
| Android | 支持 | Jetpack Compose |
| iOS | 支持 | SwiftUI (Kotlin Native) |
| macOS | 支持 | Compose Multiplatform |
| Windows | 支持 | Compose Multiplatform |
| Linux | 支持 | Compose Multiplatform |
| Web | 支持 | Compose Web (Kotlin/JS) |

## 运行

```bash
cd kotlin-multiplatform-counter-demo

# macOS / Windows / Linux (桌面)
./gradlew run

# Android (需 Android SDK)
./gradlew run

# Web (Kotlin/JS)
./gradlew jsBrowserRun
```

## 构建发布版

```bash
# 构建 macOS / Windows / Linux 桌面应用
./gradlew packageUberJarForCurrentHost

# 构建 Android APK
./gradlew assembleDebug

# 构建 Android AAB
./gradlew assembleRelease

# 构建 iOS (需 Xcode，在 macOS 上)
./gradlew embedAndSignAppleFrameworkForXcode

# 构建 Web
./gradlew jsBrowserProductionWebpack

# 构建所有平台
./gradlew packageUberJarForCurrentHost && ./gradlew assembleDebug && ./gradlew jsBrowserProductionWebpack
```

## 代码讲解

### 状态管理

```kotlin
var count by remember { mutableStateOf(0) }

Button(onClick = { count++ }) {
    Text("Add")
}
```

- 使用 `mutableStateOf` 创建响应式状态
- `by remember` 保持状态跨重组
- `count++` 触发 UI 重建

### 界面布局

```kotlin
Column(
    modifier = Modifier.fillMaxSize().padding(32.dp),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
) {
    Text(text = "Click the button to increase:")
    Surface(...) {
        Text(text = "$count", fontSize = 72.sp)
    }
    Button(onClick = { count++ }) {
        Text("Add")
    }
}
```

## 完整讲解（中文）

### Kotlin 多平台原理

Kotlin Multiplatform (KMP) 通过 Kotlin/Native 编译器将 Kotlin 代码编译到各平台：

- **JVM 平台** (Android, Server): 编译成 Java 字节码
- **Native 平台** (iOS, macOS, Windows, Linux): 编译成原生二进制
- **JS 平台** (Web): 编译成 JavaScript 或 WebAssembly

### 与 Flutter 的区别

| 特性 | Flutter | Kotlin Multiplatform |
|------|---------|---------------------|
| UI 渲染 | 自研 Skia 引擎 | 各平台原生控件 |
| 代码共享 | 100% 共享 | 业务逻辑共享，UI 平台特定 |
| 性能 | 编译到原生 | 编译到原生或 JVM |
| 开发体验 | 单一语言 Dart | 单一语言 Kotlin |

### Compose Multiplatform

JetBrains 出品的跨平台 UI 框架，基于 Kotlin/JVM：
- Android: Jetpack Compose
- Desktop: Compose Multiplatform
- Web: Compose Web

Compose Multiplatform 让桌面和 Web UI 可以复用 Android 的 Compose 代码。