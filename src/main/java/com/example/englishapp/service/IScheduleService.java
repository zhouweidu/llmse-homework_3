package com.example.englishapp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.englishapp.domain.po.Schedule;
import com.example.englishapp.domain.req.AICreateScheduleReq;
import com.example.englishapp.domain.req.AddScheduleReq;
import com.example.englishapp.domain.vo.AIScheduleVO;
import com.example.englishapp.domain.vo.ScheduleVO;

import java.util.List;

public interface IScheduleService extends IService<Schedule> {
    List<AIScheduleVO> createScheduleFromAI(AICreateScheduleReq req);

    void createSchedule(AddScheduleReq req);

    List<ScheduleVO> getscheduleListByTravelId(Long travelId);
}
