package org.sang.config;

import com.google.common.util.concurrent.RateLimiter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.concurrent.ConcurrentHashMap;

/**
 * AI请求限流器
 * 用于限制对第三方大模型API的请求频率
 */
@Component
public class AiRequestLimiter {
    
    // 每秒允许的请求数
    @Value("${ai.request.limit.per.second:10}")
    private double permitsPerSecond;
    
    // 存储不同服务的限流器
    private ConcurrentHashMap<String, RateLimiter> rateLimiters = new ConcurrentHashMap<>();
    
    // 默认服务名称
    private static final String DEFAULT_SERVICE = "default";
    
    /**
     * 初始化默认限流器
     */
    @PostConstruct
    public void init() {
        rateLimiters.put(DEFAULT_SERVICE, RateLimiter.create(permitsPerSecond));
    }
    
    /**
     * 获取默认限流器
     * @return 限流器
     */
    public RateLimiter getRateLimiter() {
        return rateLimiters.get(DEFAULT_SERVICE);
    }
    
    /**
     * 获取指定服务的限流器
     * @param serviceName 服务名称
     * @return 限流器
     */
    public RateLimiter getRateLimiter(String serviceName) {
        return rateLimiters.computeIfAbsent(serviceName, key -> RateLimiter.create(permitsPerSecond));
    }
    
    /**
     * 尝试获取令牌
     * @return 是否成功获取令牌
     */
    public boolean tryAcquire() {
        return getRateLimiter().tryAcquire();
    }
    
    /**
     * 尝试获取令牌
     * @param serviceName 服务名称
     * @return 是否成功获取令牌
     */
    public boolean tryAcquire(String serviceName) {
        return getRateLimiter(serviceName).tryAcquire();
    }
    
    /**
     * 尝试获取令牌，最多等待指定时间
     * @param timeout 超时时间（毫秒）
     * @return 是否成功获取令牌
     */
    public boolean tryAcquire(long timeout) {
        return getRateLimiter().tryAcquire(timeout);
    }
    
    /**
     * 尝试获取令牌，最多等待指定时间
     * @param serviceName 服务名称
     * @param timeout 超时时间（毫秒）
     * @return 是否成功获取令牌
     */
    public boolean tryAcquire(String serviceName, long timeout) {
        return getRateLimiter(serviceName).tryAcquire(timeout);
    }
    
    /**
     * 获取令牌（阻塞直到获取到）
     */
    public void acquire() {
        getRateLimiter().acquire();
    }
    
    /**
     * 获取令牌（阻塞直到获取到）
     * @param serviceName 服务名称
     */
    public void acquire(String serviceName) {
        getRateLimiter(serviceName).acquire();
    }
    
    /**
     * 获取指定数量的令牌（阻塞直到获取到）
     * @param permits 令牌数量
     */
    public void acquire(int permits) {
        getRateLimiter().acquire(permits);
    }
    
    /**
     * 获取指定数量的令牌（阻塞直到获取到）
     * @param serviceName 服务名称
     * @param permits 令牌数量
     */
    public void acquire(String serviceName, int permits) {
        getRateLimiter(serviceName).acquire(permits);
    }
}