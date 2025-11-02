package com.example.englishapp.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.englishapp.common.ResultResponse;
import com.example.englishapp.domain.query.PageQuery;
import com.example.englishapp.domain.req.AddTravelRequireReq;
import com.example.englishapp.domain.req.TravelRequireAIReq;
import com.example.englishapp.service.ITravelRequirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@SaCheckLogin
public class TravelRequirementController {
    private final ITravelRequirementService travelRequirementService;

    @PostMapping("/travel-require/ai")
    public ResultResponse getTravelPlanFromAI(@RequestBody @Validated TravelRequireAIReq req) {
        return ResultResponse.success(travelRequirementService.getTravelPlanFromAI(req));
    }

    @PostMapping("/travel-require")
    public ResultResponse addTravelRequirement(@RequestBody @Validated AddTravelRequireReq req) {
        return ResultResponse.success(travelRequirementService.addTravelRequirement(req));
    }

    @GetMapping("/travel-require")
    public ResultResponse getTravelRequirement(@Validated PageQuery pageQuery) {
        return ResultResponse.success(travelRequirementService.gettravelRequirement(pageQuery));
    }
}
