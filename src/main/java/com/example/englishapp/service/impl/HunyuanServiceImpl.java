package com.example.englishapp.service.impl;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import com.example.englishapp.component.UserContextManager;
import com.example.englishapp.service.IHunyuanService;
import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.hunyuan.v20230901.HunyuanClient;
import com.tencentcloudapi.hunyuan.v20230901.models.ChatCompletionsRequest;
import com.tencentcloudapi.hunyuan.v20230901.models.ChatCompletionsResponse;
import com.tencentcloudapi.hunyuan.v20230901.models.Message;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class HunyuanServiceImpl implements IHunyuanService {
    private final HunyuanClient hunyuanClient;
    // 注入上下文管理工具类
    private final UserContextManager contextManager;

    @Override
    public String chat(String prompt, Boolean newConversation) {
        // 1. 获取并转换用户ID
        long userId = StpUtil.getLoginIdAsLong();

        // 2. 处理newConversation参数（null视为强制创建新对话）
        boolean isNewConversation = (newConversation == null) || newConversation;

        // 3. 通过工具类获取上下文（自动处理超时和新对话逻辑）
        List<Message> messages = contextManager.getContext(userId, isNewConversation);

        // 4. 添加当前用户输入
        Message userMessage = new Message();
        userMessage.setRole("user");
        userMessage.setContent(prompt);
        messages.add(userMessage);

        // 5. 构建并发送请求
        ChatCompletionsRequest req = new ChatCompletionsRequest();
        req.setModel("hunyuan-lite");
        req.setMessages(messages.toArray(new Message[0]));

        try {
            log.info("用户[{}]请求大模型: {}", userId, AbstractModel.toJsonString(req));
            ChatCompletionsResponse resp = hunyuanClient.ChatCompletions(req);
            log.info("用户[{}]模型响应: {}", userId, AbstractModel.toJsonString(resp));

            // 6. 保存模型响应到上下文
            Message assistantMessage = resp.getChoices()[0].getMessage();
            messages.add(assistantMessage);

            return assistantMessage.getContent();
        } catch (TencentCloudSDKException e) {
            log.error("用户[{}]大模型调用失败", userId, e);
            throw new RuntimeException("对话服务异常，请稍后再试");
        }
    }
}