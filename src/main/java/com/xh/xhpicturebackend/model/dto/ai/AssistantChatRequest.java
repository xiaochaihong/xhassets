package com.xh.xhpicturebackend.model.dto.ai;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AssistantChatRequest {

    @Schema(description = "请求信息")
    private String message;

    @Schema(description = "用户id")
    @NotNull
    private Long userId;
}
