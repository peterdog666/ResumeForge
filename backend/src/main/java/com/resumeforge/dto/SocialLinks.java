package com.resumeforge.dto;

import lombok.Data;

/**
 * 社交链接数据结构
 */
@Data
public class SocialLinks {
    private String github;      // GitHub
    private String linkedin;    // LinkedIn
    private String blog;        // 个人博客
    private String juejin;      // 掘金
    private String twitter;    // Twitter
    private String website;    // 个人网站
}
