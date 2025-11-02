package com.example.englishapp.domain.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class LoginOrRegisterReq {
    @NotNull
    private String username;
    @NotNull
    private String password;
}
