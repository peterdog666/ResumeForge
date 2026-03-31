package com.resumeforge.dto;

import lombok.Data;

/**
 * 项目经历数据结构
 */
@Data
public class ProjectExperience {
    private String projectName;     // 项目名称
    private String role;           // 担任角色
    private String startDate;       // 开始时间
    private String endDate;         // 结束时间
    private String techStack;       // 技术栈
    private String description;     // 项目描述
    private String results;         // 项目成果
}
