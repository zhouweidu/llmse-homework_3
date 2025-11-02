package com.example.englishapp.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.example.englishapp.common.BizException;
import com.example.englishapp.domain.po.Schedule;
import com.example.englishapp.domain.po.TravelRequirement;
import com.example.englishapp.domain.req.AICreateScheduleReq;
import com.example.englishapp.domain.req.AddScheduleReq;
import com.example.englishapp.domain.vo.AIScheduleVO;
import com.example.englishapp.domain.vo.ScheduleVO;
import com.example.englishapp.domain.vo.TravelRequirementNoIdVO;
import com.example.englishapp.mapper.ScheduleMapper;
import com.example.englishapp.service.IHunyuanService;
import com.example.englishapp.service.IScheduleService;
import com.example.englishapp.util.JsonExtractUtil;
import com.example.englishapp.util.RetryUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl extends ServiceImpl<ScheduleMapper, Schedule> implements IScheduleService {
    private final IHunyuanService hunyuanService;
    private static final String prompt = "旅行需求包含总预算(budget)，总旅行时间(days)以天为单位的整数，目的地(destination)字符串，总人数(peopleCount)整数，计划名称(planName)字符串，旅行偏好(preferenceDetail)字符串。根据我给出的旅行需求json字符串，生成一个详细的旅行日程安排，包含旅行活动类型(itemType)字符串类型包括景点、餐厅、交通、住宿，旅行活动名称(itemName)字符串类型，活动开始时间(startTime)字符串格式示例2025-10-23 16:56:25，活动结束时间(endTime)字符串格式示例2025-10-23 16:56:25，活动的详细地址(location)字符串比如江苏省南京市玄武区紫金山南麓，旅行活动描述(description)字符串，花费(cost)整数单位是元，详细的旅行日程安排是一个json数组，里面有多个元素，详细的日程安排的活动开始时间从当前提问时间开始必须满足总旅行时间(days)的要求，你只输出json数组，json数据中不要有//开头的注释，不要有多余的输出，json数组以[开头，]结束，参照以下示例输出。\n" +
            "input:{\"budget\":3000,\"days\":3,\"destination\":\"西安\",\"peopleCount\":2,\"planName\":\"历史文化之旅\",\"preferenceDetail\":\"\"}\n" +
            "output:[{\"itemType\":\"景点\",\"itemName\":\"秦始皇兵马俑博物馆\",\"startTime\":\"2025-10-23 08:30:00\",\"endTime\":\"2025-10-23 12:00:00\",\"location\":\"陕西省西安市临潼区秦陵北路\",\"description\":\"参观世界第八大奇迹，感受秦朝军队的恢弘气势，了解古代陶俑制作工艺\",\"cost\":300},{\"itemType\":\"餐厅\",\"itemName\":\"西安特色面馆\",\"startTime\":\"2025-10-23 12:30:00\",\"endTime\":\"2025-10-23 13:30:00\",\"location\":\"陕西省西安市临潼区兵马俑路附近\",\"description\":\"品尝西安特色面食，如油泼面、biangbiang面，搭配特色小菜\",\"cost\":120},{\"itemType\":\"交通\",\"itemName\":\"旅游大巴\",\"startTime\":\"2025-10-23 14:00:00\",\"endTime\":\"2025-10-23 15:00:00\",\"location\":\"陕西省西安市临潼区兵马俑博物馆停车场至碑林区钟楼附近\",\"description\":\"乘坐旅游大巴从兵马俑博物馆返回西安市区，前往钟楼区域\",\"cost\":40},{\"itemType\":\"景点\",\"itemName\":\"西安钟楼\",\"startTime\":\"2025-10-23 15:30:00\",\"endTime\":\"2025-10-23 17:00:00\",\"location\":\"陕西省西安市碑林区东大街\",\"description\":\"登钟楼俯瞰西安市区街景，欣赏古代钟楼建筑结构，聆听钟楼钟声\",\"cost\":80},{\"itemType\":\"住宿\",\"itemName\":\"舒适型酒店\",\"startTime\":\"2025-10-24 00:00:00\",\"endTime\":\"2025-10-24 08:00:00\",\"location\":\"陕西省西安市碑林区南大街\",\"description\":\"入住舒适型酒店，设施齐全，保障夜间休息质量\",\"cost\":300},{\"itemType\":\"景点\",\"itemName\":\"陕西历史博物馆\",\"startTime\":\"2025-10-24 09:00:00\",\"endTime\":\"2025-10-24 12:00:00\",\"location\":\"陕西省西安市雁塔区小寨东路\",\"description\":\"参观陕西历史博物馆，观赏周秦汉唐等朝代的文物珍品，了解陕西地区历史文化\",\"cost\":0},{\"itemType\":\"餐厅\",\"itemName\":\"西安回民街美食店\",\"startTime\":\"2025-10-24 12:30:00\",\"endTime\":\"2025-10-24 14:00:00\",\"location\":\"陕西省西安市莲湖区回民街\",\"description\":\"在回民街品尝多种西安特色美食，如肉夹馍、羊肉泡馍、甑糕等\",\"cost\":180},{\"itemType\":\"交通\",\"itemName\":\"西安地铁\",\"startTime\":\"2025-10-24 14:30:00\",\"endTime\":\"2025-10-24 15:00:00\",\"location\":\"陕西省西安市莲湖区回民街至雁塔区大雁塔附近\",\"description\":\"乘坐地铁前往大雁塔景区，便捷高效游览市区景点\",\"cost\":6},{\"itemType\":\"景点\",\"itemName\":\"大雁塔\",\"startTime\":\"2025-10-24 15:30:00\",\"endTime\":\"2025-10-24 17:30:00\",\"location\":\"陕西省西安市雁塔区大雁塔路\",\"description\":\"登大雁塔，感受唐代佛教建筑风格，欣赏大雁塔广场景观\",\"cost\":50},{\"itemType\":\"住宿\",\"itemName\":\"舒适型酒店\",\"startTime\":\"2025-10-25 00:00:00\",\"endTime\":\"2025-10-25 08:00:00\",\"location\":\"陕西省西安市雁塔区大雁塔附近\",\"description\":\"继续入住舒适型酒店，靠近景点，方便次日行程\",\"cost\":300},{\"itemType\":\"景点\",\"itemName\":\"西安城墙\",\"startTime\":\"2025-10-25 09:00:00\",\"endTime\":\"2025-10-25 11:30:00\",\"location\":\"陕西省西安市碑林区永宁门附近\",\"description\":\"漫步西安明城墙，感受古代城防建筑的雄伟，俯瞰城墙内外城市风貌\",\"cost\":60},{\"itemType\":\"餐厅\",\"itemName\":\"西安特色家常菜馆\",\"startTime\":\"2025-10-25 12:00:00\",\"endTime\":\"2025-10-25 13:00:00\",\"location\":\"陕西省西安市碑林区东大街附近\",\"description\":\"品尝西安本地家常菜，体验当地饮食文化\",\"cost\":100},{\"itemType\":\"交通\",\"itemName\":\"出租车\",\"startTime\":\"2025-10-25 13:30:00\",\"endTime\":\"2025-10-25 14:00:00\",\"location\":\"陕西省西安市碑林区至西安咸阳国际机场附近\",\"description\":\"乘坐出租车前往机场，结束西安历史文化之旅\",\"cost\":120}]\n" +
            "input:{\"budget\":2000,\"days\":2,\"destination\":\"南京\",\"peopleCount\":2,\"planName\":\"经济型旅行计划\",\"preferenceDetail\":\"\"}\n" +
            "output:[{\"itemType\":\"景点\",\"itemName\":\"中山陵\",\"startTime\":\"2025-10-23 09:00:00\",\"endTime\":\"2025-10-23 11:30:00\",\"location\":\"江苏省南京市玄武区紫金山南麓\",\"description\":\"参观孙中山先生陵寝，攀登392级台阶，俯瞰南京城景，感受历史人文气息\",\"cost\":0},{\"itemType\":\"餐厅\",\"itemName\":\"南京本地小吃店\",\"startTime\":\"2025-10-23 12:00:00\",\"endTime\":\"2025-10-23 13:00:00\",\"location\":\"江苏省南京市玄武区中山陵景区附近\",\"description\":\"品尝南京特色小吃，如鸭血粉丝汤、汤包，经济实惠且符合本地口味\",\"cost\":80},{\"itemType\":\"交通\",\"itemName\":\"南京公交\",\"startTime\":\"2025-10-23 13:30:00\",\"endTime\":\"2025-10-23 14:30:00\",\"location\":\"江苏省南京市玄武区中山陵公交站至秦淮区夫子庙附近\",\"description\":\"乘坐公交前往夫子庙景区，票价低廉，可欣赏沿途城市街景\",\"cost\":4},{\"itemType\":\"景点\",\"itemName\":\"夫子庙-秦淮风光带\",\"startTime\":\"2025-10-23 15:00:00\",\"endTime\":\"2025-10-23 17:30:00\",\"location\":\"江苏省南京市秦淮区夫子庙街道\",\"description\":\"漫步夫子庙街区，观赏秦淮河水景，参观夫子庙古建筑，感受江南水乡韵味\",\"cost\":30},{\"itemType\":\"住宿\",\"itemName\":\"经济型快捷酒店\",\"startTime\":\"2025-10-24 00:00:00\",\"endTime\":\"2025-10-24 08:00:00\",\"location\":\"江苏省南京市秦淮区夫子庙附近\",\"description\":\"入住经济型快捷酒店，设施简洁实用，价格亲民，方便次日行程\",\"cost\":200},{\"itemType\":\"景点\",\"itemName\":\"南京博物院\",\"startTime\":\"2025-10-24 09:30:00\",\"endTime\":\"2025-10-24 12:00:00\",\"location\":\"江苏省南京市玄武区中山东路\",\"description\":\"参观南京博物院，观赏历史文物、艺术珍品，了解南京地区历史文化，免费开放需提前预约\",\"cost\":0},{\"itemType\":\"餐厅\",\"itemName\":\"南京家常菜馆\",\"startTime\":\"2025-10-24 12:30:00\",\"endTime\":\"2025-10-24 13:30:00\",\"location\":\"江苏省南京市玄武区南京博物院附近\",\"description\":\"品尝南京家常菜，如盐水鸭、芦蒿炒香干，性价比高，体验本地饮食风味\",\"cost\":100},{\"itemType\":\"交通\",\"itemName\":\"南京地铁\",\"startTime\":\"2025-10-24 14:00:00\",\"endTime\":\"2025-10-24 14:40:00\",\"location\":\"江苏省南京市玄武区至建邺区南京站附近\",\"description\":\"乘坐地铁前往南京站，便捷高效，为返程做准备\",\"cost\":6},{\"itemType\":\"景点\",\"itemName\":\"玄武湖公园\",\"startTime\":\"2025-10-24 15:10:00\",\"endTime\":\"2025-10-24 16:40:00\",\"location\":\"江苏省南京市玄武区玄武巷\",\"description\":\"漫步玄武湖公园，欣赏湖光山色，放松身心，结束此次经济型旅行\",\"cost\":0},{\"itemType\":\"交通\",\"itemName\":\"出租车\",\"startTime\":\"2025-10-24 17:10:00\",\"endTime\":\"2025-10-24 17:40:00\",\"location\":\"江苏省南京市玄武区玄武湖公园至南京站\",\"description\":\"乘坐出租车前往南京站，确保顺利返程，费用经济合理\",\"cost\":30}]\n" +
            "input:%s\n" +
            "output:";

    @Override
    public List<AIScheduleVO> createScheduleFromAI(AICreateScheduleReq req) {
        TravelRequirement travelRequirement = Db.getById(req.getTravelId(), TravelRequirement.class);
        if (travelRequirement == null) {
            throw BizException.of("旅行需求不存在");
        }
        TravelRequirementNoIdVO noIdVO = new TravelRequirementNoIdVO();
        BeanUtil.copyProperties(travelRequirement, noIdVO);
        String finalPrompt = String.format(prompt, JSONUtil.toJsonStr(noIdVO));
        return RetryUtil.retryWithException(
                () -> {
                    String aiResponse = hunyuanService.chat(finalPrompt, true);
                    String json = JsonExtractUtil.extractPureJson(aiResponse);
                    return JSONUtil.toList(json, AIScheduleVO.class);
                },
                3,
                Exception.class
        );
    }

    @Override
    @Transactional
    public void createSchedule(AddScheduleReq req) {
        ArrayList<Schedule> schedules = new ArrayList<>(req.getList().size());
        for (AIScheduleVO vo : req.getList()) {
            Schedule schedule = new Schedule();
            BeanUtil.copyProperties(vo, schedule);
            schedule.setTravelRequirementId(req.getTravelId());
            schedules.add(schedule);
        }
        this.saveBatch(schedules);
    }

    @Override
    public List<ScheduleVO> getscheduleListByTravelId(Long travelId) {
        List<Schedule> scheduleList = this.lambdaQuery()
                .eq(Schedule::getTravelRequirementId, travelId)
                .orderByAsc(Schedule::getStartTime)
                .list();
        if (scheduleList == null || scheduleList.isEmpty()) {
            return Collections.emptyList();
        }
        return scheduleList.stream().map(schedule -> {
            ScheduleVO vo = new ScheduleVO();
            BeanUtil.copyProperties(schedule, vo);
            return vo;
        }).collect(Collectors.toList());
    }
}
