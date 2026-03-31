package com.resumeforge.util;

import com.resumeforge.dto.*;

/**
 * 简历数据辅助工具类
 * 提供简历数据的常用判断和处理方法
 */
public class ResumeHelper {

    /**
     * 检查某个模块是否启用
     */
    public static boolean isSectionEnabled(ResumeDTO resume, String section) {
        if (resume == null || resume.getEnabledSections() == null) {
            return true; // 默认全部启用
        }
        return resume.getEnabledSections().contains(section);
    }

    /**
     * 判断是否为现代模板
     */
    public static boolean isModernTemplate(ResumeDTO resume) {
        return "modern".equals(resume.getTemplate());
    }

    /**
     * 判断是否为简约模板
     */
    public static boolean isMinimalTemplate(ResumeDTO resume) {
        return "minimal".equals(resume.getTemplate());
    }

    /**
     * 判断是否为经典模板
     */
    public static boolean isClassicTemplate(ResumeDTO resume) {
        return "classic".equals(resume.getTemplate()) || resume.getTemplate() == null;
    }

    /**
     * 判断列表是否为空
     */
    public static boolean isEmpty(java.util.List<?> list) {
        return list == null || list.isEmpty();
    }

    /**
     * 判断字符串是否为空
     */
    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 安全获取字符串
     */
    public static String safeString(String str) {
        return str == null ? "" : str;
    }

    /**
     * 获取技能熟练度对应的中文显示
     */
    public static String getSkillLevelText(String level) {
        if (level == null) return "";
        switch (level) {
            case "expert": return "精通";
            case "proficient": return "熟练";
            case "familiar": return "了解";
            default: return level;
        }
    }

    /**
     * 获取学历对应的中文显示
     */
    public static String getDegreeText(String degree) {
        if (degree == null) return "";
        switch (degree) {
            case "bachelor": return "本科";
            case "master": return "硕士";
            case "doctor": return "博士";
            case "associate": return "大专";
            default: return degree;
        }
    }
}
