package com.resumeforge.dto;

import lombok.Data;

/**
 * 教育经历数据结构
 */
@Data
public class Education {
    private String schoolName;      // 学校名称
    private String degree;          // 学历（本科/硕士/博士/大专）
    private String major;            // 专业
    private String startDate;        // 开始时间
    private String endDate;          // 结束时间
    private String gpa;              // GPA/排名
    private String courses;          // 主修课程
    private String awards;           // 获奖情况
}
