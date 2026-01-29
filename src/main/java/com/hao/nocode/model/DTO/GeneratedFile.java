package com.hao.nocode.model.DTO;

import lombok.Builder;
import lombok.Data;

/**
 * 生成的文件DTO
 */
@Data
@Builder
public class GeneratedFile {
    private String filePath;      // 文件路径：src/App.vue
    private String content;        // 文件内容
    private String fileType;       // 文件类型：component, 
}
