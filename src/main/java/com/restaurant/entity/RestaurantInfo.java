package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 餐厅信息实体类
 * 用于存储餐厅的基本信息，包括名称、logo、公告、评分、地址、电话等
 */
@Data
@TableName("restaurant_info")
public class RestaurantInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 餐厅名称
     */
    private String name;

    /**
     * 餐厅Logo图片URL
     */
    private String logoUrl;

    /**
     * 餐厅公告/通知
     */
    private String notice;

    /**
     * 餐厅评分
     */
    private BigDecimal rating;

    /**
     * 餐厅地址
     */
    private String address;

    /**
     * 餐厅联系电话
     */
    private String phone;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
