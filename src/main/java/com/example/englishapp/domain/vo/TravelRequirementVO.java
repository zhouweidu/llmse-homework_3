package com.example.englishapp.domain.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TravelRequirementVO {
    private Long id;
    private Long budget;
    private Integer days;
    private String destination;
    private Integer peopleCount;
    private String planName;
    private String preferenceDetail;
    private LocalDateTime createTime;
}
