package com.example.englishapp.domain.req;

import com.example.englishapp.domain.vo.AIScheduleVO;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
public class AddScheduleReq {
    @NotNull
    private Long travelId;
    @NotNull
    private List<AIScheduleVO> list;
}
