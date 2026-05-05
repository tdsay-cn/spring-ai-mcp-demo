# MCP Server Stdio - Stdio 协议 MCP 服务器

基于 Stdio (标准输入输出) 协议的 MCP 服务器，提供学生查询工具。

## 模块简介

本模块是 MCP 协议的 Stdio 服务器实现，通过标准输入输出通信，不启动 Web 容器，包含学生查询相关的工具。

## 技术栈

- Java 21
- Spring Boot 4.0.6
- Spring AI 2.0.0-M5

## 配置说明

### application.yaml

```yaml
spring:
  application:
    name: mcp-server-stdio
  main:
    web-application-type: none           # 不启动Web容器
    banner-mode: off                     # 关闭Spring Boot启动横幅
  ai:
    mcp:
      server:
        name: tdsay-student-mcp          # MCP服务器名称
        version: 1.0.0                   # 服务器版本

logging:
  level:
    root: OFF                            # 关闭日志输出
```

## 提供的工具

### 学生查询工具

- `tdsay_get_all_students` - 查询土豆丝学院的所有学生
- `tdsay_get_students_with_min_score` - 查询分数高于指定值的学生

工具实现位置：`src/main/java/com/tdsay/mcpserverstdio/tool/StudentToolService.java`

## 快速开始

### 前置条件

- JDK 21+
- Maven 3.6+

### 启动步骤

#### 方式一：直接运行 jar 包

```bash
mvn clean package -DskipTests
java -jar target/mcp-server-stdio-0.0.1-SNAPSHOT.jar
```

#### 方式二：通过 MCP 客户端启动

在客户端的 `mcp-servers.json` 中配置后，启动客户端时会自动启动此服务器。

## 项目结构

```
mcp-server-stdio/
├── src/main/java/com/tdsay/mcpserverstdio/
│   ├── McpServerStdioApplication.java
│   └── tool/
│       └── StudentToolService.java    # 学生查询工具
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
    @McpTool(
        name = "your_tool_name",
        description = "工具描述"
    )
    public ReturnType yourMethod(ParamType param) {
        // 实现逻辑
    }
}
```

## Stdio 服务器特点

- 不启动 Web 容器，资源占用更少
- 通过标准输入输出通信
- 适合作为本地服务使用
- 可直接通过 MCP 客户端启动
