package com.example.englishapp.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.example.englishapp.domain.dto.PageDTO;
import com.example.englishapp.domain.po.TravelRequirement;
import com.example.englishapp.domain.query.PageQuery;
import com.example.englishapp.domain.req.AddTravelRequireReq;
import com.example.englishapp.domain.req.TravelRequireAIReq;
import com.example.englishapp.domain.vo.TravelRequirementNoIdVO;
import com.example.englishapp.domain.vo.TravelRequirementVO;

public interface ITravelRequirementService extends IService<TravelRequirement> {
    TravelRequirementNoIdVO getTravelPlanFromAI(TravelRequireAIReq req);

    TravelRequirement addTravelRequirement(AddTravelRequireReq req);

    PageDTO<TravelRequirementVO> gettravelRequirement(PageQuery pageQuery);
}
