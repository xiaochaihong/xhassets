package com.xh.xhpicturebackend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xh.xhpicturebackend.model.entity.Picture;
import org.apache.ibatis.annotations.Param;

import java.util.Map;

/**
* @author xinhong
* @description 针对表【picture(图片)】的数据库操作Mapper
 * @createDate 2024-12-11 20:45:51
* @Entity com.xh.xhcturebackend.model.entity.Picture
*/
public interface PictureMapper extends BaseMapper<Picture> {

    /**
     * 批量增量更新图片点赞数
     *
     * @param thumbCountMap key 为图片 id，value 为点赞数量增量（可为正负）
     */
    void batchUpdateThumbCount(@Param("thumbCountMap") Map<Long, Long> thumbCountMap);
}




