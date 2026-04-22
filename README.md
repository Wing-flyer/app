# 待办事项 Todo App

一个使用 Kotlin + Jetpack Compose 构建的待办事项管理 Android 应用。

## 功能特性

- ✅ 添加/编辑/删除待办事项
- ✅ 标记任务完成状态
- ✅ 设置优先级（高/中/低）
- ✅ 分类标签管理
- ✅ 筛选视图（全部/进行中/已完成）
- ✅ 本地数据持久化（Room 数据库）
- ✅ Material Design 3 设计语言

## 技术栈

| 技术 | 说明 |
|------|------|
| Kotlin | 编程语言 |
| Jetpack Compose | UI 框架 |
| Room | 本地数据库 |
| MVVM | 架构模式 |
| Material 3 | 设计系统 |

## 截图

（待添加）

## 运行项目

### 环境要求

- Android Studio Hedgehog 或更高版本
- JDK 17+
- Android SDK 35+

### 构建 APK

```bash
./gradlew assembleDebug
```

APK 输出路径：`app/build/outputs/apk/debug/app-debug.apk`

## 安装应用

1. 下载 APK 文件到手机
2. 在手机上打开并允许安装
3. 启动应用

## 项目结构

```
app/src/main/java/com/example/todo/
├── data/           # 数据层
│   ├── TodoEntity.kt
│   ├── TodoDao.kt
│   └── TodoDatabase.kt
├── repository/     # 数据仓库
│   └── TodoRepository.kt
├── viewmodel/      # 视图模型
│   └── TodoViewModel.kt
├── ui/            # 用户界面
│   ├── theme/
│   ├── screens/
│   ├── components/
│   └── navigation/
└── MainActivity.kt
```

## 许可证

MIT License