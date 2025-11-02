package com.example.englishapp.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.englishapp.common.ResultResponse;
import com.example.englishapp.domain.req.AICreateScheduleReq;
import com.example.englishapp.domain.req.AddScheduleReq;
import com.example.englishapp.service.IScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@SaCheckLogin
public class ScheduleController {
    private final IScheduleService scheduleService;

    @PostMapping("/schedule/ai")
    public ResultResponse createScheduleFromAI(@RequestBody @Validated AICreateScheduleReq req) {
        return ResultResponse.success(scheduleService.createScheduleFromAI(req));
    }

    @PostMapping("/schedule")
    public ResultResponse createSchedule(@RequestBody @Validated AddScheduleReq req) {
        scheduleService.createSchedule(req);
        return ResultResponse.success();
    }

    @GetMapping("/schedule")
    public ResultResponse getSchedules(@RequestParam Long travelId) {
        return ResultResponse.success(scheduleService.getscheduleListByTravelId(travelId));
    }
}
