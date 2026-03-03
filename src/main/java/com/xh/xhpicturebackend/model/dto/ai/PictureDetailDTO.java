package com.xh.xhpicturebackend.model.dto.ai;


import lombok.Data;

import java.util.List;

/**
 * 提供给大模型使用的图片详情（精简版）
 */
@Data
public class PictureDetailDTO {

    private Long id;

    private String name;

    private String url;

    private String thumbnailUrl;

    private List<String> tags;

    private String category;

    private Long spaceId;

    private String spaceName;

    private Integer likeCount;

    private String ownerUserName;
}

