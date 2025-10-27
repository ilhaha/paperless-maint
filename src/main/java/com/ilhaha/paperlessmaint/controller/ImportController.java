package com.ilhaha.paperlessmaint.controller;

import com.ilhaha.paperlessmaint.service.ImportService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.Map;

/**
 * @author ilhaha
 * @Create 2025/10/24 14:25
 */
@RestController
@RequestMapping("/import")
public class ImportController {

    @Resource
    private ImportService importService;

    /**
     * 导入基础数据（账号、电梯）
     * @param files 上传的文件列表
     * @return 上传结果
     */
    @PostMapping("/base/data")
    public Map<String, Object> importBaseData(@RequestParam("files") MultipartFile[] files) {
       return importService.importBaseData(files);
    }
}
