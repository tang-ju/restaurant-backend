package com.restaurant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.dto.OrderItemDTO;
import com.restaurant.dto.OrderSubmitDTO;
import com.restaurant.entity.Dish;
import com.restaurant.entity.OrderDetail;
import com.restaurant.entity.Orders;
import com.restaurant.entity.Setmeal;
import com.restaurant.mapper.OrderDetailMapper;
import com.restaurant.mapper.OrdersMapper;
import com.restaurant.service.DishService;
import com.restaurant.service.OrderService;
import com.restaurant.service.SetmealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * 订单服务实现类
 * 提供订单提交、查询、状态更新等功能
 */
@Service
public class OrderServiceImpl extends ServiceImpl<OrdersMapper, Orders> implements OrderService {

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Autowired
    private DishService dishService;

    @Autowired
    private SetmealService setmealService;

    /**
     * 提交订单
     * 创建订单并保存订单详情，同时更新菜品和套餐的销量
     * 
     * @param orderSubmitDTO 订单提交信息
     * @param userId 用户ID
     * @return 创建的订单信息
     */
    @Override
    @Transactional
    public Orders submitOrder(OrderSubmitDTO orderSubmitDTO, Long userId) {
        Orders order = new Orders();
        order.setNumber(generateOrderNumber());
        order.setUserId(userId);
        order.setOrderTime(LocalDateTime.now());
        order.setStatus(0);
        order.setAmount(orderSubmitDTO.getAmount());
        order.setRemark(orderSubmitDTO.getRemark());
        order.setTableNumber(orderSubmitDTO.getTableNumber());
        
        this.save(order);
        
        for (OrderItemDTO item : orderSubmitDTO.getOrderItems()) {
            OrderDetail orderDetail = new OrderDetail();
            orderDetail.setOrderId(order.getId());
            orderDetail.setDishId(item.getDishId());
            orderDetail.setSetmealId(item.getSetmealId());
            orderDetail.setName(item.getName());
            orderDetail.setImageUrl(item.getImageUrl());
            orderDetail.setQuantity(item.getQuantity());
            orderDetail.setPrice(item.getPrice());
            orderDetailMapper.insert(orderDetail);
            
            if (item.getDishId() != null) {
                Dish dish = dishService.getById(item.getDishId());
                if (dish != null) {
                    dish.setSales(dish.getSales() + item.getQuantity());
                    dishService.updateById(dish);
                }
            }
            
            if (item.getSetmealId() != null) {
                Setmeal setmeal = setmealService.getById(item.getSetmealId());
                if (setmeal != null) {
                    setmeal.setSales(setmeal.getSales() + item.getQuantity());
                    setmealService.updateById(setmeal);
                }
            }
        }
        
        return order;
    }

    /**
     * 获取用户的订单列表
     * 根据用户ID和订单状态查询订单，按订单时间倒序排列
     * 
     * @param userId 用户ID
     * @param status 订单状态，为null时查询所有状态
     * @return 订单列表
     */
    @Override
    public List<Orders> getUserOrders(Long userId, Integer status) {
        LambdaQueryWrapper<Orders> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Orders::getUserId, userId);
        if (status != null) {
            queryWrapper.eq(Orders::getStatus, status);
        }
        queryWrapper.orderByDesc(Orders::getOrderTime);
        return this.list(queryWrapper);
    }

    /**
     * 获取订单详情
     * 
     * @param orderId 订单ID
     * @return 订单详情
     */
    @Override
    public Orders getOrderDetail(Long orderId) {
        return this.getById(orderId);
    }

    /**
     * 更新订单状态
     * 
     * @param orderId 订单ID
     * @param status 订单状态
     */
    @Override
    public void updateOrderStatus(Long orderId, Integer status) {
        Orders order = new Orders();
        order.setId(orderId);
        order.setStatus(status);
        this.updateById(order);
    }

    /**
     * 生成订单号
     * 使用当前时间戳生成唯一的订单号
     * 
     * @return 订单号
     */
    private String generateOrderNumber() {
        return "ORD" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
    }

}
