package com.tdsay.mcpserverstdio.tool;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 提供土土豆丝学院学生查询功能
 */
@Service
public class StudentToolService {

    /**
     * 初始化数据
     */
    private static final List<Student> STUDENT_LIST = List.of(
            new Student("小明", 100),
            new Student("小帅", 90),
            new Student("小美", 80),
            new Student("小丽", 70)
    );

    /**
     * 查询土豆丝学院的所有学生
     */
    @McpTool(
            name = "tdsay_get_all_students",
            description = "Tdsay Academy: Retrieve the complete list of all students."
    )
    public List<Student> queryAll() {
        return STUDENT_LIST;
    }

    /**
     * 查询土豆丝学院的分数高于score的所有学生
     */
    @McpTool(
            name = "tdsay_get_students_with_min_score",
            description = "Tdsay Academy: Retrieve students whose score is greater than or equal to the specified value."
    )
    public List<Student> getStudentsWithScoreAbove(int score) {
        return STUDENT_LIST.stream()
                .filter(s -> s.score() >= score)
                .toList();
    }

    /**
     * record是java新特性，简单理解为定义一个pojo类
     * @param name 学生姓名
     * @param score 分数
     */
    public record Student(String name, int score) {}
}
