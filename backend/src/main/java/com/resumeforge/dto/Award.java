package com.resumeforge.dto;

import lombok.Data;

/**
 * 荣誉奖项数据结构
 */
@Data
public class Award {
    private String awardName;      // 奖项名称
    private String organization;   // 颁发机构
    private String date;           // 获奖时间
    private String description;    // 奖项描述
}
