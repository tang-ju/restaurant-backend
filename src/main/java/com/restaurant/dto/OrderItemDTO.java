package com.restaurant.dto;

import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 订单明细DTO
 * 用于存储订单中的单个菜品或套餐信息
 */
@Data
public class OrderItemDTO implements Serializable {

    /**
     * 菜品ID
     */
    private Long dishId;

    /**
     * 套餐ID
     */
    private Long setmealId;

    /**
     * 菜品/套餐名称
     */
    private String name;

    /**
     * 菜品/套餐图片URL
     */
    private String imageUrl;

    /**
     * 数量
     */
    private Integer quantity;

    /**
     * 单价
     */
    private BigDecimal price;

}
