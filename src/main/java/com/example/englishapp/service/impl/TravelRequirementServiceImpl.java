package com.example.englishapp.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.englishapp.domain.dto.PageDTO;
import com.example.englishapp.domain.po.TravelRequirement;
import com.example.englishapp.domain.query.PageQuery;
import com.example.englishapp.domain.req.AICreateScheduleReq;
import com.example.englishapp.domain.req.AddScheduleReq;
import com.example.englishapp.domain.req.AddTravelRequireReq;
import com.example.englishapp.domain.req.TravelRequireAIReq;
import com.example.englishapp.domain.vo.AIScheduleVO;
import com.example.englishapp.domain.vo.TravelRequirementNoIdVO;
import com.example.englishapp.domain.vo.TravelRequirementVO;
import com.example.englishapp.mapper.TravelRequirementMapper;
import com.example.englishapp.service.IHunyuanService;
import com.example.englishapp.service.IScheduleService;
import com.example.englishapp.service.ITravelRequirementService;
import com.example.englishapp.util.JsonExtractUtil;
import com.example.englishapp.util.RetryUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TravelRequirementServiceImpl extends ServiceImpl<TravelRequirementMapper, TravelRequirement> implements ITravelRequirementService {
    private final IHunyuanService hunyuanService;
    private static final String TRAVEL_REQUIREMENT_PROMPT = "根据我给出的旅游需求，生成一个旅行计划，包含总预算(budget)，总旅行时间(days)以天为单位的整数，目的地(destination)字符串，总人数(peopleCount)整数，计划名称(planName)字符串，旅行偏好(preferenceDetail)字符串。我的旅行需求如果没有包含这6个数据信息，你补充完整6个信息进行输出。你只输出json格式的数据，json数据中不要有//开头的注释，不要有多余的输出，参照以下示例输出。\n" +
            "input:我想去日本，5天，总共三人，预算1万元，喜欢美食和动漫，带孩子\n" +
            "output:{\"destination\":\"日本\",\"days\":5,\"peopleCount\":3,\"planName\":\"家庭旅游计划\",\"budget\":10000,\"preferenceDetail\":\"美食和动漫\"}\n" +
            "input:我想去北京，三天，总共2人，预算8000元，带孩子，想参观故宫\n" +
            "output:{\"destination\":\"北京\",\"days\":3,\"peopleCount\":2,\"planName\":\"亲子游计划\",\"budget\":8000,\"preferenceDetail\":\"参观故宫\"}\n" +
            "input:我想去南京，3天，预算2000元\n" +
            "output:{\"destination\":\"南京\",\"days\":3,\"peopleCount\":2,\"planName\":\"经济型旅行计划\",\"budget\":2000,\"preferenceDetail\":\"\"}\n" +
            "input:%s\n" +
            "output:";
    private final IScheduleService scheduleService;

    @Override
    public TravelRequirementNoIdVO getTravelPlanFromAI(TravelRequireAIReq req) {
        String prompt = String.format(TRAVEL_REQUIREMENT_PROMPT, req.getSpeech());
        return RetryUtil.retryWithException(
                () -> {
                    String aiResponse = hunyuanService.chat(prompt, true);
                    String json = JsonExtractUtil.extractPureJson(aiResponse);
                    return JSONUtil.toBean(json, TravelRequirementNoIdVO.class);
                },
                3,
                Exception.class
        );
    }

    @Override
    @Transactional
    public TravelRequirement addTravelRequirement(AddTravelRequireReq req) {
        TravelRequirement travelRequirement = new TravelRequirement();
        BeanUtil.copyProperties(req, travelRequirement);
        travelRequirement.setUserId(StpUtil.getLoginIdAsLong());
        save(travelRequirement);
        AICreateScheduleReq aiCreateScheduleReq = new AICreateScheduleReq();
        aiCreateScheduleReq.setTravelId(travelRequirement.getId());
        List<AIScheduleVO> scheduleFromAI = scheduleService.createScheduleFromAI(aiCreateScheduleReq);
        AddScheduleReq addScheduleReq = new AddScheduleReq();
        addScheduleReq.setTravelId(travelRequirement.getId());
        addScheduleReq.setList(scheduleFromAI);
        scheduleService.createSchedule(addScheduleReq);
        return travelRequirement;
    }

    @Override
    public PageDTO<TravelRequirementVO> gettravelRequirement(PageQuery pageQuery) {
        Page<TravelRequirement> page = this.lambdaQuery()
                .eq(TravelRequirement::getUserId, StpUtil.getLoginIdAsLong())
                .page(pageQuery.toMpPageDefaultSortByCreateTimeDesc());
        if (CollUtil.isEmpty(page.getRecords())) {
            return PageDTO.empty(page);
        }
        return PageDTO.of(page, record ->
                {
                    TravelRequirementVO vo = new TravelRequirementVO();
                    BeanUtil.copyProperties(record, vo);
                    return vo;
                }
        );
    }
}
