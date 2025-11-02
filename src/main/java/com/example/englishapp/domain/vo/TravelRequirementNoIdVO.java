package com.example.englishapp.domain.vo;

import lombok.Data;

@Data
public class TravelRequirementNoIdVO {
    private Long budget;
    private Integer days;
    private String destination;
    private Integer peopleCount;
    private String planName;
    private String preferenceDetail;
}
