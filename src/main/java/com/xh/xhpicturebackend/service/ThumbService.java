package com.xh.xhpicturebackend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.xh.xhpicturebackend.model.dto.thumb.DoThumbRequest;
import com.xh.xhpicturebackend.model.entity.Thumb;
import jakarta.servlet.http.HttpServletRequest;

public interface ThumbService extends IService<Thumb> {

    /**
     * 点赞
     *
     * @param doThumbRequest 点赞请求
     * @param request        请求
     * @return 是否成功
     */
    Boolean doThumb(DoThumbRequest doThumbRequest, HttpServletRequest request);

    /**
     * 取消点赞
     *
     * @param doThumbRequest
     * @param request
     * @return {@link Boolean }
     */
    Boolean undoThumb(DoThumbRequest doThumbRequest, HttpServletRequest request);


    /**
     * 是否点赞
     *
     * @param PictureId 博客id
     * @param userId 用户id
     * @return 是否点赞
     */
    Boolean hasThumb(Long PictureId, Long userId);
}
