package com.example.englishapp.controller;

import com.example.englishapp.common.ResultResponse;
import com.example.englishapp.domain.req.LoginOrRegisterReq;
import com.example.englishapp.service.IUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final IUserService userService;

    @PostMapping("/login")
    public ResultResponse login(@Validated @RequestBody LoginOrRegisterReq req) {
        return ResultResponse.success(userService.login(req.getUsername(), req.getPassword()));
    }

    @PostMapping("/register")
    public ResultResponse register(@Validated @RequestBody LoginOrRegisterReq req) {
        return ResultResponse.success(userService.register(req.getUsername(), req.getPassword()));
    }
}
