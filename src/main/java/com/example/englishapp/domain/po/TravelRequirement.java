package com.example.englishapp.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 旅行要求实体类
 * 对应数据库travel_requirement表
 */
@Data
@TableName("travel_requirement")
public class TravelRequirement {

    /**
     * 主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联用户ID（外键，对应user表的id）
     */
    private Long userId;

    /**
     * 计划名称
     */
    private String planName;

    /**
     * 目的地
     */
    private String destination;

    /**
     * 旅行天数
     */
    private Integer days;

    /**
     * 预算（元存储）
     */
    private Long budget;

    /**
     * 出行人数
     */
    private Integer peopleCount;

    /**
     * 偏好详情
     */
    private String preferenceDetail;

    /**
     * 创建时间（自动生成）
     */
    private LocalDateTime createTime;

    /**
     * 更新时间（自动刷新）
     */
    @TableField(update = "now()")

    private LocalDateTime updateTime;
}