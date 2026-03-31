package com.resumeforge.dto;

import lombok.Data;

/**
 * 基本信息数据结构
 */
@Data
public class BasicInfo {
    private String name;          // 姓名
    private String gender;        // 性别
    private String age;           // 年龄
    private String phone;         // 电话
    private String email;         // 邮箱
    private String city;           // 所在城市
    private String avatar;        // 头像（base64）
    
    // 求职意向
    private String targetPosition;   // 期望职位
    private String expectedSalary;   // 期望薪资
    private String availability;     // 到岗时间
}
