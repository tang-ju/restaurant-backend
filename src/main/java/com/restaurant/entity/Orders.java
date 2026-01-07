package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体类
 * 用于存储订单信息，包括订单号、用户ID、订单时间、状态、金额、备注、桌号等
 */
@Data
@TableName("orders")
public class Orders implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单号
     */
    private String number;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 下单时间
     */
    private LocalDateTime orderTime;

    /**
     * 订单状态：1待付款，2待接单，3制作中，4配送中，5已完成，6已取消
     */
    private Integer status;

    /**
     * 订单总金额
     */
    private BigDecimal amount;

    /**
     * 订单备注
     */
    private String remark;

    /**
     * 桌号
     */
    private String tableNumber;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
