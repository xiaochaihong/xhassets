package com.xh.xhpicturebackend.controller;

import com.xh.xhpicturebackend.common.BaseResponse;
import com.xh.xhpicturebackend.common.ResultUtils;
import com.xh.xhpicturebackend.exception.BusinessException;
import com.xh.xhpicturebackend.exception.ErrorCode;
import com.xh.xhpicturebackend.model.dto.thumb.DoThumbRequest;
import com.xh.xhpicturebackend.model.entity.Picture;
import com.xh.xhpicturebackend.service.PictureService;
import com.xh.xhpicturebackend.service.ThumbService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/thumb")
public class ThumbController {

    @Resource
    private ThumbService thumbService;

    @PostMapping("/do")
    public BaseResponse<Boolean> thumb(@RequestBody DoThumbRequest doThumbRequest, HttpServletRequest request) {

        return ResultUtils.success(thumbService.doThumb(doThumbRequest, request));
    }

    @PostMapping("/undo")
    public BaseResponse<Boolean> undoThumb(@RequestBody DoThumbRequest doThumbRequest, HttpServletRequest request) {
        Boolean success = thumbService.undoThumb(doThumbRequest, request);
        return ResultUtils.success(success);
    }

    // 新增注入
    @Resource
    private PictureService pictureService;

    // 新增接口：GET /thumb/count?pictureId=123
    @GetMapping("/count")
    public BaseResponse<Long> getThumbCount(@RequestParam("pictureId") Long pictureId) {
        if (pictureId == null || pictureId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR, "图片 id 非法");
        }
        Picture picture = pictureService.getById(pictureId);
        if (picture == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND_ERROR, "图片不存在");
        }
        Long thumbCount = picture.getThumbCount();
        if (thumbCount == null) {
            thumbCount = 0L;
        }
        return ResultUtils.success(thumbCount);
    }


}
