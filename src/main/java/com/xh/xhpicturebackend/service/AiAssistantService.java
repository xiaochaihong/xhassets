package com.xh.xhpicturebackend.service;

import com.xh.xhpicturebackend.model.dto.ai.AssistantChatRequest;
import com.xh.xhpicturebackend.model.dto.ai.AssistantChatResponse;

public interface AiAssistantService {
    /**
     * 大模型对话
     *
     * @param request 请求
     * @return 回复封装
     */
    AssistantChatResponse chat(AssistantChatRequest request);
}
