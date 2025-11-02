package com.example.englishapp.domain.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class UpdatePasswordReq {
    @NotNull
    private String username;
    @NotNull
    private String oldPassword;
    @NotNull
    private String newPassword;
}
