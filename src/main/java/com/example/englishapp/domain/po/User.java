package com.example.englishapp.domain.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("`user`") // 指定对应的数据库表名
public class User {

    /**
     * 主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 创建时间
     * 对应数据库的CURRENT_TIMESTAMP默认值，插入时自动生成
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     * 对应数据库的ON UPDATE CURRENT_TIMESTAMP，更新时自动刷新
     */
    @TableField(update = "now()")

    private LocalDateTime updateTime;
}
