package com.example.englishapp.domain.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AICreateScheduleReq {
    @NotNull
    private Long travelId;
}
