package com.resumeforge.dto;

import lombok.Data;

/**
 * 工作经历数据结构
 */
@Data
public class WorkExperience {
    private String companyName;     // 公司名称
    private String position;        // 职位
    private String startDate;       // 开始时间
    private String endDate;         // 结束时间
    private String description;     // 工作描述（富文本）
    private String achievements;    // 主要成就
}
