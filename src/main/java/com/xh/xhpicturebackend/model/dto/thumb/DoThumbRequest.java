package com.xh.xhpicturebackend.model.dto.thumb;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class DoThumbRequest {

    @Schema(description = "图片id")
    private Long pictureId;

}
