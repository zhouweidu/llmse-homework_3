package com.example.englishapp.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 行程实体类
 * 对应数据库schedule表
 */
@Data
@TableName("schedule")
public class Schedule {

    /**
     * 主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 关联旅行要求ID（外键，对应travel_requirement表的id）
     */
    private Long travelRequirementId;

    /**
     * 行程项类型（枚举约束：景点/餐厅/交通/住宿）
     * 建议实际开发中使用枚举类映射，此处简化为String
     */
    private String itemType;

    /**
     * 行程项名称
     */
    private String itemName;

    /**
     * 开始时间
     */
    private LocalDateTime startTime;

    /**
     * 结束时间
     */
    private LocalDateTime endTime;

    /**
     * 地点
     */
    private String location;

    /**
     * 扩展信息（JSON格式字符串存储）
     */
    private String extJson;

    /**
     * 描述
     */
    private String description;

    /**
     * 费用（元存储）
     */
    private Long cost;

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