package com.example.englishapp.domain.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class TravelRequireAIReq {
    @NotNull
    private String speech;
}
