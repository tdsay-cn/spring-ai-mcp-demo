package com.tdsay.mcpserverhttp.tool;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.stereotype.Service;

@Service
public class MathToolService {
    @McpTool(name = "tdsay_math_add", description = "两数相加")
    public Integer add(int a, int b) {
        return a + b;
    }

    @McpTool(name = "tdsay_math_sub", description = "两数相减")
    public Integer sub(int a, int b) {
        return a - b;
    }
}