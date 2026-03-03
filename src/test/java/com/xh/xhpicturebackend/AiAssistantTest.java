package com.xh.xhpicturebackend;

import com.xh.xhpicturebackend.model.dto.ai.AssistantChatRequest;
import com.xh.xhpicturebackend.model.dto.ai.AssistantChatResponse;
import com.xh.xhpicturebackend.service.AiAssistantService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class AiAssistantTest {


    @Resource
    private AiAssistantService aiAssistantService;


    @Test
    void testChat() {

        AssistantChatRequest assistantChatRequest = new AssistantChatRequest();
        assistantChatRequest.setMessage("帮我设计一个整理图片空间的方案");
        assistantChatRequest.setUserId(1L);

        AssistantChatResponse chat = aiAssistantService.chat(assistantChatRequest);
        String content = chat.getContent();

        Assertions.assertNotNull(content);
    }
}
