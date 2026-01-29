package com.hao.nocode.model.DTO;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;
/**
 * 上下文DTO，不可变
 */
@Data
public class VueProjectContext {

    private String sessionId;
    private VueProjectRequest request;
    private final List<GeneratedFile> generatedFiles;
    private final String currentStep;


    private VueProjectContext(Builder builder) {
        this.sessionId = builder.sessionId;
        this.request = builder.request;
        this.generatedFiles = builder.generatedFiles;
        this.currentStep = builder.currentStep;
    }

    public static Builder builder() {
        return new Builder();
    }

    // 只读方法
    public String getSessionId() { return sessionId; }
    public VueProjectRequest getRequest() { return request; }
    public List<GeneratedFile> getGeneratedFiles() { return generatedFiles; }
    public String getCurrentStep() { return currentStep; }
    
    // Builder类
    public static class Builder {
        private String sessionId;
        private VueProjectRequest request;
        private List<GeneratedFile> generatedFiles = new ArrayList<>();
        private String currentStep = "INIT";
        
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        
        public Builder request(VueProjectRequest request) {
            this.request = request;
            return this;
        }
        
        public Builder addGeneratedFile(GeneratedFile file) {
            this.generatedFiles.add(file);
            return this;
        }
        
        public Builder currentStep(String step) {
            this.currentStep = step;
            return this;
        }
        
        public VueProjectContext build() {
            return new VueProjectContext(this);
        }
    }
    
}
