package com.tdsay.mcpserverstdio;

import com.tdsay.mcpserverstdio.tool.StudentToolService;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class McpServerStdioApplication {

    public static void main(String[] args) {
        SpringApplication.run(McpServerStdioApplication.class, args);
    }

//    @Bean
//    public List<ToolCallback> myTools(StudentToolService studentToolService) {
//        return List.of(ToolCallbacks.from(studentToolService));
//    }
}
