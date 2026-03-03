package com.xh.xhpicturebackend.controller;

import com.xh.xhpicturebackend.common.BaseResponse;
import com.xh.xhpicturebackend.common.ResultUtils;
import com.xh.xhpicturebackend.model.dto.ai.AssistantChatRequest;
import com.xh.xhpicturebackend.model.dto.ai.AssistantChatResponse;
import com.xh.xhpicturebackend.service.AiAssistantService;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
public class AiAssistantController {

    @Resource
    private AiAssistantService aiAssistantService;


    @PostMapping("/chat")
    public BaseResponse<AssistantChatResponse> getAssistant(@RequestBody @Validated AssistantChatRequest request) {
        return ResultUtils.success(aiAssistantService.chat(request));
    }
}
