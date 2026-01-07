package com.restaurant.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 订单提交DTO
 * 用于接收前端提交的订单数据
 */
@Data
public class OrderSubmitDTO implements Serializable {

    /**
     * 订单明细列表
     */
    private List<OrderItemDTO> orderItems;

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
     * 用户ID
     */
    private long userId;

}
