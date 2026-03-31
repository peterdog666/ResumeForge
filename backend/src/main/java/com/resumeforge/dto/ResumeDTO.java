package com.resumeforge.dto;

import lombok.Data;
import java.util.List;

/**
 * 简历完整数据结构
 * 包含所有模块信息和配置
 */
@Data
public class ResumeDTO {
    // 基本信息（必填）
    private BasicInfo basicInfo;
    
    // 教育经历（可多条）
    private List<Education> educations;
    
    // 工作经历（可多条）
    private List<WorkExperience> workExperiences;
    
    // 项目经历（可多条）
    private List<ProjectExperience> projectExperiences;
    
    // 技能特长
    private Skills skills;
    
    // 荣誉奖项（可多条）
    private List<Award> awards;
    
    // 自我评价
    private String selfEvaluation;
    
    // 证书资质（可多条）
    private List<Certificate> certificates;
    
    // 兴趣爱好
    private String hobbies;
    
    // 社交链接
    private SocialLinks socialLinks;
    
    // 模板类型：classic / modern / minimal
    private String template;
    
    // 用户开启的模块列表
    private List<String> enabledSections;
}
