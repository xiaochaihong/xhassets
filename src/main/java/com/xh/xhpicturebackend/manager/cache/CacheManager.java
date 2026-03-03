package com.xh.xhpicturebackend.manager.cache;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.LongAdder;

@Component
@Slf4j
public class CacheManager {
    private Cache<String, Object> localCache;
    // 热度统计：每个 compositeKey 一个计数器，1 分钟窗口
    private Cache<String, LongAdder> hotCounter;
    /**
     * 方案 A：在统计窗口内访问次数 >= 阈值，认为是热 key，才写入本地缓存。
     * 默认值偏保守：避免冷 key 大量进入本地缓存挤占空间。
     */
    private static final int HOT_THRESHOLD = 50;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Bean
    public Cache<String, Object> localCache() {
        // 本地缓存：只缓存热 key 的值
        localCache = Caffeine.newBuilder()
                .maximumSize(1000)
                .expireAfterWrite(5, TimeUnit.MINUTES)
                .build();
        // 热度计数器：固定窗口统计（expireAfterWrite 约等于窗口大小）
        hotCounter = Caffeine.newBuilder()
                .maximumSize(50_000)
                .expireAfterWrite(1, TimeUnit.MINUTES)
                .build();
        return localCache;
    }

    // 辅助方法：构造复合 key
    private String buildCacheKey(String hashKey, String key) {
        return hashKey + ":" + key;
    }

    public Object get(String hashKey, String key) {
        String compositeKey = buildCacheKey(hashKey, key);

        // 0) 访问计数 +1（这一步就是“判断热 key”的依据）
        // hotCounter 由 localCache() 初始化；若未来调整 Bean 初始化顺序，可在这里做兜底初始化
        LongAdder adder = hotCounter.get(compositeKey, k -> new LongAdder());
        adder.increment();
        long count = adder.sum();

        // 1) 先查本地缓存
        Object value = localCache.getIfPresent(compositeKey);
        if (value != null) return value;

        // 2) 查 Redis
        Object redisValue = redisTemplate.opsForHash().get(hashKey, key);
        if (redisValue == null) return null;

        // 3) 只有热 key 才写入本地缓存
        if (count >= HOT_THRESHOLD) {
            localCache.put(compositeKey, redisValue);
        }

        return redisValue;
    }

    public void putIfPresent(String hashKey, String key, Object value) {
        String compositeKey = buildCacheKey(hashKey, key);
        Object object = localCache.getIfPresent(compositeKey);
        if (object == null) {
            return;
        }
        localCache.put(compositeKey, value);
    }
}
