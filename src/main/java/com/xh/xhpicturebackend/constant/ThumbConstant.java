package com.xh.xhpicturebackend.constant;


public interface ThumbConstant {

    /**
     * 博客点赞数缓存 key 前缀
     */
    String USER_THUMB_KEY_PREFIX = "thumb:";

    /**
     * 博客分布式锁前缀
     **/
    String USER_LOCK_KEY_PREFIX = "thumb:lock:";

    /**
     * 博客创建时间缓存 key 前缀，value 为 createTime 毫秒时间戳
     */
    String BLOG_CREATE_TIME_KEY_PREFIX = "blog:createTime:";

    /**
     * 热数据：发布在多少天内的博客走 Redis，超过则走 MySQL
     */
    int HOT_DAYS = 30;

    /**
     * 时间戳
     */
    String TEMP_THUMB_KEY_PREFIX = "thumb:temp:%s";

    /**
     * 当前未点赞
     */
    Long UN_THUMB_CONSTANT = 0L;


}
