package com.hao.nocode.model.DTO;

import java.io.Serializable;

import lombok.Builder;
import lombok.Data;
/**
 * Vue项目请求DTO(用户输入)
 * 包含用户输入的消息和项目描述
 * @author Hao
 */
@Data
@Builder
public class VueProjectRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private String projectName;
    private String projectDescription;
    private String userRequirement;
    //private String vueVersion; // "3.0" or "2.0"
    //private String buildTool;   // "vite" or "webpack"
}

    

