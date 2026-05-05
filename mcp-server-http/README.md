# MCP Server HTTP - HTTP 协议 MCP 服务器

基于 HTTP 协议的 MCP 服务器，提供数学计算工具。

## 模块简介

本模块是 MCP 协议的 HTTP 服务器实现，通过 HTTP 流式通信提供服务，包含数学计算相关的工具。

## 技术栈

- Java 21
- Spring Boot 4.0.6
- Spring AI 2.0.0-M5

## 配置说明

### application.yaml

```yaml
spring:
  application:
    name: mcp-server-streamable
  ai:
    mcp:
      server:
        enabled: true
        name: tdsay-math-mcp
        version: 1.0.0
        protocol: stateless

logging:
  level:
    io.modelcontextprotocol: trace
    org.springframework.ai.mcp: trace
```

## 提供的工具

### 数学计算工具

- `tdsay_math_add` - 两数相加
- `tdsay_math_sub` - 两数相减

工具实现位置：`src/main/java/com/tdsay/mcpserverhttp/tool/MathToolService.java`

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.6+

### 启动步骤

启动 `McpServerHttpApplication` 类

服务器将在 `http://localhost:8080` 启动

## 项目结构

```
mcp-server-http/
├── src/main/java/com/tdsay/mcpserverhttp/
│   ├── McpServerHttpApplication.java
│   └── tool/
│       └── MathToolService.java     # 数学工具
├── src/main/resources/
│   └── application.yaml
└── pom.xml
```

## 如何添加新工具

1. 创建一个新的 Service 类
2. 使用 `@Service` 注解
3. 使用 `@McpTool` 注解标记方法
4. 方法会自动注册为 MCP 工具

```java
@Service
public class YourToolService {
    @McpTool(name = "your_tool_name", description = "工具描述")
    public ReturnType yourMethod(ParamType param) {
        // 实现逻辑
    }
}
```
