package com.hao.nocode.aiservice;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.TokenStream;

public interface VueAiservice {
    @SystemMessage(fromResource = "my-prompt-template.txt")
    TokenStream chatToCode(String userMessage);

}
