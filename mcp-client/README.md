# MCP Client - MCP 客户端

MCP 客户端模块，用于连接和调用多个 MCP 服务器。

## 模块简介

本模块是 MCP 协议的客户端实现，支持连接两种类型的 MCP 服务器：
- **Stdio 服务器** - 通过标准输入输出通信
- **HTTP 服务器** - 通过 HTTP 流式通信

## 技术栈

- Java 21
- Spring Boot 4.0.6
- Spring AI 2.0.0-M5

## 配置说明

### application.yaml

```yaml
spring:
  application:
    name: mcp-client
  ai:
    mcp:
      client:
        stdio: # stdio模式相关参数
          servers-configuration: classpath:mcp-servers.json # 配置参数
        streamable-http: # streamable-http 式相关参数
          connections:
            server1:
              url: http://localhost:8080 # mcp server 地址
#            server2: 可以配置多个mcp服务
#              url: http://otherserver:8081
#              endpoint: /custom-sse
```

### mcp-servers.json

配置 Stdio 类型的 MCP 服务器连接：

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
        "自己的路径/mcp-server-stdio/target/mcp-server-stdio-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.6+

### 启动步骤

1. 确保 MCP 服务器已启动（HTTP 服务器需要先启动，Stdio 服务器通过配置自动启动）
2. 修改 `mcp-servers.json` 中的 jar 包路径为实际路径
3. 运行测试类 `McpClientApplicationTests` 中的测试方法

### 测试方法说明

测试类位置：`src/test/java/com/tdsay/mcpclient/McpClientApplicationTests.java`

- `callStdioToolWithParameter()` - 手写参数方式调用 Stdio 服务器工具
- `callStdioToolWithConfig()` - 配置文件方式调用 Stdio 服务器工具
- `callHttpTool()` - 调用 HTTP 服务器工具

## 项目结构

```
mcp-client/
├── src/main/java/com/tdsay/mcpclient/
│   └── McpClientApplication.java    # 主启动类
├── src/main/resources/
│   ├── application.yaml             # 应用配置
│   └── mcp-servers.json             # MCP 服务器配置
└── pom.xml
```
