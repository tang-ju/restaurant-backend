package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.dto.OrderSubmitDTO;
import com.restaurant.entity.Orders;

import java.util.List;

/**
 * 订单服务接口
 * 提供订单相关的业务操作
 */
public interface OrderService extends IService<Orders> {

    /**
     * 提交订单
     * @param orderSubmitDTO 订单提交信息
     * @param userId 用户ID
     * @return 创建的订单信息
     */
    Orders submitOrder(OrderSubmitDTO orderSubmitDTO, Long userId);

    /**
     * 获取用户的订单列表
     * @param userId 用户ID
     * @param status 订单状态，为null时查询所有状态
     * @return 订单列表
     */
    List<Orders> getUserOrders(Long userId, Integer status);

    /**
     * 获取订单详情
     * @param orderId 订单ID
     * @return 订单详情
     */
    Orders getOrderDetail(Long orderId);

    /**
     * 更新订单状态
     * @param orderId 订单ID
     * @param status 订单状态
     */
    void updateOrderStatus(Long orderId, Integer status);

}
