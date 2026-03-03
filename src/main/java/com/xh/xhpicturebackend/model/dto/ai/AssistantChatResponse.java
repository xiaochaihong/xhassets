package com.xh.xhpicturebackend.model.dto.ai;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class AssistantChatResponse {

    @Schema(description = "回复内容")
    private String content;

    public void setContent(String content) {
        this.content = content;
    }
}
