package com.restaurant.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 菜品实体类
 * 用于存储菜品信息，包括名称、分类、价格、图片、描述、库存、状态、评分、销量、标签等
 */
@Data
@TableName("dish")
public class Dish implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 菜品名称
     */
    private String name;

    /**
     * 分类ID
     */
    private Long categoryId;

    /**
     * 菜品价格
     */
    private BigDecimal price;

    /**
     * 菜品图片URL
     */
    private String imageUrl;

    /**
     * 菜品描述
     */
    private String description;

    /**
     * 库存数量
     */
    private Integer stock;

    /**
     * 状态：1起售，0停售
     */
    private Integer status;

    /**
     * 菜品评分
     */
    private BigDecimal rating;

    /**
     * 销量
     */
    private Integer sales;

    /**
     * 菜品标签
     */
    private String tags;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
