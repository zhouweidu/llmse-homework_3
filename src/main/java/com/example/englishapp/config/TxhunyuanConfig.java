package com.example.englishapp.config;

import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.hunyuan.v20230901.HunyuanClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class TxhunyuanConfig {
    private final SecretKeyConfig secretKeyConfig;

    @Bean
    public HunyuanClient hunyuanClient() {
        // 在这里配置并返回 CvmClient 实例
        // 1. 初始化凭证
        Credential cred = new Credential(
                secretKeyConfig.getHySecretId(),
                secretKeyConfig.getHySecretKey()
        );
        // 3. 初始化混元客户端
        return new HunyuanClient(cred, "");
    }
}
