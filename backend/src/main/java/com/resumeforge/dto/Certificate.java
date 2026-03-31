package com.resumeforge.dto;

import lombok.Data;

/**
 * 证书资质数据结构
 */
@Data
public class Certificate {
    private String certName;        // 证书名称
    private String organization;    // 颁发机构
    private String date;            // 获取时间
    private String certNumber;      // 证书编号
}
