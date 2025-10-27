package com.ilhaha.paperlessmaint.service;

import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * @author ilhaha
 * @Create 2025/10/24 14:28
 */public interface ImportService {
    /**
     * 导入基础数据（账号、电梯）
     * @param files 上传的文件列表
     * @return 上传结果
     */
    Map<String, Object> importBaseData(MultipartFile[] files);
}
