# 监测平台模组 (Monitor Platform Mod)

<div align="center">

![Minecraft](https://img.shields.io/badge/Minecraft-1.21.11-green?style=flat-square)
![Fabric](https://img.shields.io/badge/Fabric-0.16.0+-orange?style=flat-square)
![Java](https://img.shields.io/badge/Java-21-blue?style=flat-square)
![License](https://img.shields.io/badge/License-MIT-yellow?style=flat-square)

**一款专为 Minecraft Fabric 服务器设计的玩家监测工具**

[功能特性](#-功能特性) • [安装说明](#-安装说明) • [使用方法](#-使用方法) • [开发指南](#-开发指南)

</div>

---

## 📖 项目简介

监测平台模组是一款面向 Minecraft 服务器的实用工具，帮助玩家实时掌握服务器内所有在线玩家的位置和状态信息。通过简洁直观的 GUI 面板，您可以快速查看玩家所在的维度、精确坐标和生物群系等信息。

### 适用场景

- 🔍 查看服务器玩家分布情况
- 📍 快速定位其他玩家位置
- 📊 了解玩家在各维度的分布
- 🤝 促进玩家间互动协作

---

## ✨ 功能特性

### 核心功能

| 功能 | 描述 |
|------|------|
| 🔑 **快捷键面板** | 默认绑定 `M` 键，可在设置中自定义按键 |
| 🔓 **无权限限制** | 所有玩家均可使用 |
| 📡 **实时数据** | 面板打开时数据每秒自动刷新 |
| ⚠️ **滚动列表** | 暂未实现，待后续更新 |

### 面板显示内容

| 列名 | 说明 |
|------|------|
| 玩家名称 | 显示玩家游戏昵称 |
| 所在世界 | 显示维度名称（主世界/地狱/末地） |
| 坐标 | 显示玩家精确坐标 XYZ |
| 群系 | 显示玩家当前所在生物群系 |

### UI 特性

- 📐 居中显示，占据屏幕约 60-70% 区域
- 🎨 斑马纹行背景，清晰易读
- 🌙 深色主题，不干扰游戏体验

---

## ⚙️ 环境要求

| 组件 | 版本要求 |
|------|----------|
| Minecraft | 1.21.11 |
| Fabric Loader | >= 0.16.0 |
| Fabric API | 最新稳定版 |
| Java | 21 |

> ⚠️ **注意**：本模组需要同时在客户端和服务端安装才能正常工作。

---

## 📥 安装说明

### 前置准备

1. 确保已安装 [Fabric Loader](https://fabricmc.net/use/)（0.16.0 或更高版本）
2. 下载并安装对应版本的 [Fabric API](https://modrinth.com/mod/fabric-api)

### 安装步骤

```bash
# 1. 下载模组 jar 文件
# 2. 将文件放入 Minecraft 目录下的 mods 文件夹
# Windows: %APPDATA%\.minecraft\mods\
# Linux: ~/.minecraft/mods/
# macOS: ~/Library/Application Support/minecraft/mods/

# 3. 启动游戏即可
```

### 文件说明

| 文件 | 说明 |
|------|------|
| `monitor-platform-1.0.0.jar` | 模组主文件（推荐下载） |
| `monitor-platform-1.0.0-sources.jar` | 源代码文件（开发者可选） |

---

## 🎮 使用方法

### 快速开始

1. **进入服务器** - 登录安装了本模组的服务器
2. **按下 M 键** - 打开监测面板
3. **查看信息** - 面板实时显示所有在线玩家
4. **关闭面板** - 按 `ESC` 键

### 自定义按键

```
游戏菜单 → 选项 → 控制 → 按键绑定 → 监测平台 → 打开监测面板
```

### 权限说明

- ✅ 所有玩家均可使用本模组查看在线玩家信息
- 📊 适用于多人服务器环境

---

## 🔧 开发指南

### 项目结构

```
monitor-platform/
├── src/main/java/com/monitorplatform/
│   ├── MonitorPlatformMod.java      # 模组主类
│   ├── client/
│   │   ├── MonitorClient.java       # 客户端入口
│   │   ├── keybind/                 # 按键绑定
│   │   ├── network/                 # 客户端网络处理
│   │   └── screen/                  # GUI 界面
│   ├── server/
│   │   └── network/                 # 服务端网络处理
│   ├── data/                        # 数据模型
│   └── network/                     # 网络数据包定义
├── src/main/resources/
│   ├── fabric.mod.json              # Fabric 模组配置
│   └── assets/monitorplatform/      # 资源文件
├── build.gradle                     # Gradle 构建配置
└── gradle.properties                # Gradle 属性配置
```

### 构建项目

```bash
# 克隆项目
git clone https://github.com/your-repo/monitor-platform.git
cd monitor-platform

# 构建
./gradlew build

# 生成的 jar 文件位于 build/libs/ 目录
```

### 开发环境

```bash
# 生成 IDE 配置
./gradlew genSources
./gradlew eclipse    # Eclipse 用户
./gradlew idea       # IntelliJ IDEA 用户

# 运行测试客户端
./gradlew runClient

# 运行测试服务端
./gradlew runServer
```

### 技术栈

- **Fabric API** - 模组加载框架
- **Fabric Networking API** - 网络通信 (CustomPayload)
- **Minecraft GUI 系统** - Screen / Widget 组件

---

## 📋 更新日志

### v1.0.0

- ✅ 基础面板显示功能
- ✅ 快捷键绑定（默认 M 键）
- ✅ 所有玩家均可使用
- ✅ 实时数据刷新
- ✅ 四列数据展示（玩家名/世界/坐标/群系）
- ⚠️ 滚动功能暂未实现（待后续更新）

---

## 🤝 贡献指南

欢迎提交 Issue 和 Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启 Pull Request

---

## 📄 许可证

本项目采用 [MIT License](LICENSE) 开源协议。

---

## 📞 联系方式

如有问题或建议，欢迎通过以下方式联系：

- 📧 提交 [Issue](../../issues)
- 💬 参与 [Discussions](../../discussions)

---

<div align="center">

**⭐ 如果这个项目对你有帮助，请给一个 Star！⭐**

Made with ❤️ for Minecraft Players

</div>