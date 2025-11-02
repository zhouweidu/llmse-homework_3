package com.example.englishapp.component;

import com.tencentcloudapi.hunyuan.v20230901.models.Message;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 对话上下文管理工具类（含过期清理）
 */
@Slf4j
@Component
public class UserContextManager {
    // 存储用户上下文：key=用户ID，value=上下文信息（消息+最后交互时间）
    private final Map<Long, UserContext> userContextMap = new ConcurrentHashMap<>();
    // 对话超时时间（默认1小时，单位：毫秒）
    private final long timeoutMillis = 1 * 60 * 60 * 1000;

    /**
     * 获取用户对话上下文（若超时则自动清除并返回新上下文）
     *
     * @param userId          用户ID
     * @param newConversation 是否强制创建新对话
     * @return 对话消息列表
     */
    public List<Message> getContext(Long userId, boolean newConversation) {
        // 强制创建新对话或上下文不存在：初始化新上下文
        if (newConversation || !userContextMap.containsKey(userId)) {
            List<Message> newMessages = new ArrayList<>();
            userContextMap.put(userId, new UserContext(newMessages));
            log.debug("用户[{}]初始化新对话上下文", userId);
            return newMessages;
        }

        // 检查现有上下文是否超时
        UserContext context = userContextMap.get(userId);
        long currentTime = System.currentTimeMillis();
        if (currentTime - context.getLastActiveTime() > timeoutMillis) {
            // 超时：清除旧上下文，创建新上下文
            List<Message> newMessages = new ArrayList<>();
            userContextMap.put(userId, new UserContext(newMessages));
            log.debug("用户[{}]对话超时（{}ms），已重置上下文", userId, timeoutMillis);
            return newMessages;
        }

        // 未超时：更新最后交互时间，返回现有消息列表
        context.updateLastActiveTime();
        return context.getMessages();
    }

    /**
     * 定时清理超时对话上下文（每30分钟执行一次）
     * 注解说明：fixedRate = 1800000 表示每隔30分钟（1800000毫秒）执行一次
     */
    @Scheduled(fixedRate = 1800000)
    public void cleanExpiredContexts() {
        long currentTime = System.currentTimeMillis();
        int removedCount = 0;

        // 遍历并清理超时上下文
        for (Map.Entry<Long, UserContext> entry : userContextMap.entrySet()) {
            Long userId = entry.getKey();
            UserContext context = entry.getValue();

            if (currentTime - context.getLastActiveTime() > timeoutMillis) {
                userContextMap.remove(userId);
                removedCount++;
                log.debug("清理用户[{}]超时对话上下文", userId);
            }
        }

        log.info("定时清理完成，共清除超时对话上下文{}个", removedCount);
    }

    /**
     * 手动清除指定用户的上下文（用于强制重置）
     *
     * @param userId 用户ID
     */
    public void removeContext(Long userId) {
        userContextMap.remove(userId);
        log.debug("手动清除用户[{}]对话上下文", userId);
    }
}