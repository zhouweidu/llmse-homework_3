package com.example.englishapp.component;

import com.tencentcloudapi.hunyuan.v20230901.models.Message;
import lombok.Data;
import java.util.List;

/**
 * 存储用户对话上下文及最后交互时间
 */
@Data
public class UserContext {
    // 对话消息列表
    private List<Message> messages;
    // 最后交互时间（毫秒时间戳）
    private long lastActiveTime;

    public UserContext(List<Message> messages) {
        this.messages = messages;
        this.lastActiveTime = System.currentTimeMillis();
    }

    // 更新最后交互时间为当前时间
    public void updateLastActiveTime() {
        this.lastActiveTime = System.currentTimeMillis();
    }
}