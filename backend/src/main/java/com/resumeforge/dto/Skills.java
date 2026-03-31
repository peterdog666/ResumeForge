package com.resumeforge.dto;

import lombok.Data;
import java.util.List;

/**
 * 技能特长数据结构
 */
@Data
public class Skills {
    private List<SkillItem> items;      // 技能列表
    private List<LanguageSkill> languages;  // 语言能力
}

/**
 * 单个技能项
 */
@Data
class SkillItem {
    private String category;    // 技能分类（编程语言/框架/工具/数据库等）
    private String name;         // 技能名称
    private String level;        // 熟练度（精通/熟练/了解）
}

/**
 * 语言能力
 */
@Data
class LanguageSkill {
    private String language;    // 语言名称
    private String level;       // 等级
}
