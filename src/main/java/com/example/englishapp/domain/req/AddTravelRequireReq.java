package com.example.englishapp.domain.req;

import lombok.Data;

import javax.validation.constraints.NotNull;

@Data
public class AddTravelRequireReq {
    @NotNull
    private Long budget;
    @NotNull
    private Integer days;
    @NotNull
    private String destination;
    @NotNull
    private Integer peopleCount;
    @NotNull
    private String planName;
    @NotNull
    private String preferenceDetail;
}
