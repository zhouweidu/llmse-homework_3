package com.example.englishapp.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "")
@Data
public class SecretKeyConfig {
    private String hySecretId;
    private String hySecretKey;
    private String gdJsKey;
    private String gdJsSecret;
    private String gdWebKey;
}
