package com.example.englishapp.domain.vo;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AIScheduleVO {
    private String itemType;
    private String itemName;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String location;
    private String description;
    private Long cost;
}
