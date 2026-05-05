# MCP 学习项目 - Spring AI Model Context Protocol

一个基于 Spring AI + Model Context Protocol (MCP) 的学习项目，包含客户端和两种类型的服务器实现，帮助开发者快速上手 MCP 协议的使用。

## 项目简介

本项目是一个**学习 Spring AI MCP 使用方法的教学项目**，通过实现完整的客户端-服务器示例，帮助开发者掌握 MCP 协议的核心概念和实现方式。

📝 详细教程请参考：`https://blog.tdsay.cn`

## 学习内容

### MCP 核心概念

1. **MCP 协议** - 了解 Model Context Protocol 的工作原理
2. **Stdio 服务器** - 通过标准输入输出通信的 MCP 服务器
3. **HTTP 服务器** - 通过 HTTP 流式通信的 MCP 服务器
4. **MCP 客户端** - 连接和使用多个 MCP 服务器
5. **工具注册** - 使用 `@McpTool` 注解注册自定义工具
6. **工具调用** - AI 模型调用注册的工具

### 关键代码位置

- Stdio 服务器工具: `mcp-server-stdio/src/main/java/com/tdsay/mcpserverstdio/tool/StudentToolService.java`
- HTTP 服务器工具: `mcp-server-http/src/main/java/com/tdsay/mcpserverhttp/tool/MathToolService.java`
- 客户端测试: `mcp-client/src/test/java/com/tdsay/mcpclient/McpClientApplicationTests.java`

## 技术栈

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.6-brightgreen.svg)
![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Spring AI](https://img.shields.io/badge/Spring%20AI-2.0.0--M5-blue.svg)

### 后端

- Java 21
- Spring Boot 4.0.6
- Spring AI 2.0.0-M5
- MCP (Model Context Protocol)

## 项目结构

```
mcp/
├── mcp-client/                          # MCP 客户端
│   ├── src/main/java/com/tdsay/mcpclient/
│   │   └── McpClientApplication.java    # 客户端启动类
│   ├── src/main/resources/
│   │   ├── application.yaml             # 客户端配置
│   │   └── mcp-servers.json             # MCP 服务器连接配置
│   └── pom.xml
├── mcp-server-http/                     # HTTP 协议 MCP 服务器
│   ├── src/main/java/com/tdsay/mcpserverhttp/
│   │   ├── McpServerHttpApplication.java
│   │   └── tool/
│   │       └── MathToolService.java     # 数学工具
│   ├── src/main/resources/
│   │   └── application.yaml
│   └── pom.xml
└── mcp-server-stdio/                    # Stdio 协议 MCP 服务器
    ├── src/main/java/com/tdsay/mcpserverstdio/
    │   ├── McpServerStdioApplication.java
    │   └── tool/
    │       └── StudentToolService.java  # 学生查询工具
    ├── src/main/resources/
    │   └── application.yaml
    └── pom.xml
```

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.6+

### 构建项目

1. 克隆项目

```bash
git clone <repository-url>
cd mcp
```

### 启动服务器

#### Stdio 服务器

启动仅做测试jar包运行是否有问题，实际使用时会通过client启动。

```bash
cd mcp-server-stdio
mvn clean package -DskipTests
java -jar target/mcp-server-stdio-0.0.1-SNAPSHOT.jar
```

#### HTTP 服务器

启动 `McpServerHttpApplication` 类

HTTP 服务器将在 `http://localhost:8080` 启动

### 配置客户端

修改 `mcp-client/src/main/resources/mcp-servers.json` 文件，配置 MCP 服务器连接：

```json
{
  "mcpServers": {
    "tdsay-student-mcp": {
      "disabled": false,
      "timeout": 60,
      "type": "stdio",
      "command": "java",
      "args": [
        "-jar",
        "你的项目路径/mcp-server-stdio/target/mcp-server-stdio-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

### 启动客户端

运行测试类 `mcp-client/src/test/java/com/tdsay/mcpclient/McpClientApplicationTests` 中的测试方法来调用 MCP 工具。

## 功能说明

### 提供的工具

#### Stdio 服务器 - 学生管理工具

- `tdsay_get_all_students` - 查询土豆丝学院的所有学生
- `tdsay_get_students_with_min_score` - 查询分数高于指定值的学生

#### HTTP 服务器 - 数学工具

- `tdsay_math_add` - 两数相加
- `tdsay_math_sub` - 两数相减

## 注意事项

⚠️ **重要说明**：这是一个**学习 Spring AI MCP 的 Demo 项目**，仅供技术学习和研究使用。

- 本项目主要用于学习 MCP 协议的使用方法
- Spring AI 2.0.0-M5 版本不是一个稳定版，仅供学习
- 可根据实际需求扩展更多自定义工具
- 请根据实际环境修改路径配置

## 许可证

本项目仅供学习和研究使用。
