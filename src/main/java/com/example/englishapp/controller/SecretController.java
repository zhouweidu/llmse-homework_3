package com.example.englishapp.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.englishapp.common.ResultResponse;
import com.example.englishapp.config.SecretKeyConfig;
import com.example.englishapp.domain.vo.SecretVO;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@SaCheckLogin
public class SecretController {
    private final SecretKeyConfig secretKeyConfig;

    @GetMapping("/secret")
    public ResultResponse getSecret() {
        SecretVO secretVO = new SecretVO();
        secretVO.setGdJsKey(secretKeyConfig.getGdJsKey());
        secretVO.setGdJsSecret(secretKeyConfig.getGdJsSecret());
        secretVO.setGdWebKey(secretKeyConfig.getGdWebKey());
        return ResultResponse.success(secretVO);
    }
}
