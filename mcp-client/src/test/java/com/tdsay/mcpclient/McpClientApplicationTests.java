package com.tdsay.mcpclient;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import io.modelcontextprotocol.client.transport.ServerParameters;
import io.modelcontextprotocol.client.transport.StdioClientTransport;
import io.modelcontextprotocol.json.McpJsonDefaults;
import io.modelcontextprotocol.spec.McpSchema;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Duration;
import java.util.List;
import java.util.Map;

@SpringBootTest
class McpClientApplicationTests {

    /**
     * 使用配置文件的方式使用，spring帮我们配置并注册好了client
     * ps: 目前的版本不支持Map注入，也不支持选择性的注入， 如果有多个只能获取指定下标或者根据参数过滤获取了。
     */
    @Autowired
    private List<McpSyncClient> mcpSyncClients;

    /**
     * 手写调用参数
     */
    @Test
    void callStdioToolWithParameter() {
        // MCP Server的调用参数配置
        ServerParameters stdioParams = ServerParameters.builder("java")
                .args("-jar", "F:\\WorkSpace\\mcp\\mcp-server-stdio\\target\\mcp-server-stdio-0.0.1-SNAPSHOT.jar")
                .build();

        // 创建Stdio的Client运输通道，用标准输入/输出（stdin/stdout）来和 MCP Server 通信的客户端传输层实现。
        StdioClientTransport stdioClientTransport = new StdioClientTransport(stdioParams,McpJsonDefaults.getMapper());

        // 使用同步的方式创建MCP Clint ， 配置连接超时时间
        McpSyncClient mcpClient = McpClient.sync(stdioClientTransport).requestTimeout(Duration.ofSeconds(60)).build();

        // 初始化，创建连接
        mcpClient.initialize();

        // 获取工具列表
        McpSchema.ListToolsResult listToolsResult = mcpClient.listTools();
        System.out.println("mcp server 集合： " + listToolsResult.tools());

        // 创建调用工具的请求，CallToolRequest(String name, Map<String, Object> arguments) name是工具列表返回的工具名称，map是参数
        McpSchema.CallToolRequest callToolRequest = new McpSchema.CallToolRequest("tdsay_get_students_with_min_score", Map.of("score", 88));

        //调用MCP Server的工具
        McpSchema.CallToolResult callToolResult = mcpClient.callTool(callToolRequest);
        System.out.println("调用结果：" + callToolResult.content());

        // 关闭会话，结束子进程，释放资源
        mcpClient.closeGracefully();
    }

    /**
     * 通过配置的方式调用
     */
    @Test
    void callStdioToolWithConfig() {
        // 因为只配置了一个，所以直接获取第一个。
        McpSyncClient mcpClient = mcpSyncClients.getFirst();

        // 获取工具集合
        McpSchema.ListToolsResult listToolsResult = mcpClient.listTools();
        System.out.println("mcp server 工具集合： " + listToolsResult.tools());

        // 构建调用工具以及参数
        McpSchema.CallToolRequest callToolRequest = new McpSchema.CallToolRequest("tdsay_get_students_with_min_score", Map.of("score", 88));

        // 用MCP Server的工具
        McpSchema.CallToolResult callToolResult = mcpClient.callTool(callToolRequest);
        System.out.println("调用结果：" + callToolResult.content());

        // 关闭会话，结束子进程，释放资源
        mcpClient.closeGracefully();
    }

    /**
     * 通过配置的方式调用
     */
    @Test
    void callHttpTool() {
        // http client在配置里是第2个
        McpSyncClient mcpClient = mcpSyncClients.get(1);

        // 获取工具集合
        McpSchema.ListToolsResult listToolsResult = mcpClient.listTools();
        System.out.println("mcp server 工具集合： " + listToolsResult.tools());

        // 构建调用工具以及参数
        McpSchema.CallToolRequest callToolRequest = new McpSchema.CallToolRequest("tdsay_math_add", Map.of("a", 2,"b",6));

        // 用MCP Server的工具
        McpSchema.CallToolResult callToolResult = mcpClient.callTool(callToolRequest);
        System.out.println("调用结果：" + callToolResult.content());

        // 关闭会话，释放资源
        mcpClient.closeGracefully();
    }

}
