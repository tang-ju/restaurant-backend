package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.restaurant.common.Result;
import com.restaurant.dto.OrderSubmitDTO;
import com.restaurant.entity.OrderDetail;
import com.restaurant.entity.Orders;
import com.restaurant.mapper.OrderDetailMapper;
import com.restaurant.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单管理控制器
 * 处理订单相关的接口，包括提交订单、获取用户订单列表、获取订单详情等功能
 */
@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    /**
     * 提交订单接口
     * 接收前端提交的订单数据，创建订单并返回订单信息
     * @param request 包含userId、tableNumber、remark、orderItems的订单数据
     * @return 包含创建的订单信息的Result对象
     */
    @PostMapping("/submit")
    public Result<Orders> submitOrder(@RequestBody Map<String, Object> request) {
        log.info("用户提交订单：{}", request);
        
        Long userId = ((Number) request.get("userId")).longValue();
        String tableNumber = (String) request.get("tableNumber");
        String remark = (String) request.get("remark");
        
        List<Map<String, Object>> orderItemsList = (List<Map<String, Object>>) request.get("orderItems");
        
        OrderSubmitDTO orderSubmitDTO = new OrderSubmitDTO();
        orderSubmitDTO.setUserId(userId);
        orderSubmitDTO.setTableNumber(tableNumber);
        orderSubmitDTO.setRemark(remark);
        
        List<com.restaurant.dto.OrderItemDTO> orderItems = new ArrayList<>();
        for (Map<String, Object> item : orderItemsList) {
            com.restaurant.dto.OrderItemDTO orderItem = new com.restaurant.dto.OrderItemDTO();
            if (item.get("dishId") != null) {
                orderItem.setDishId(((Number) item.get("dishId")).longValue());
            }
            if (item.get("setmealId") != null) {
                orderItem.setSetmealId(((Number) item.get("setmealId")).longValue());
            }
            orderItem.setName((String) item.get("name"));
            orderItem.setQuantity(((Number) item.get("quantity")).intValue());
            orderItem.setPrice(new java.math.BigDecimal(item.get("price").toString()));
            orderItems.add(orderItem);
        }
        
        orderSubmitDTO.setOrderItems(orderItems);
        
        java.math.BigDecimal totalAmount = java.math.BigDecimal.ZERO;
        for (com.restaurant.dto.OrderItemDTO item : orderItems) {
            totalAmount = totalAmount.add(item.getPrice().multiply(new java.math.BigDecimal(item.getQuantity())));
        }
        orderSubmitDTO.setAmount(totalAmount);
        
        Orders order = orderService.submitOrder(orderSubmitDTO, userId);
        return Result.success(order);
    }

    /**
     * 获取用户订单列表接口
     * 根据用户ID和订单状态查询用户的订单列表
     * @param userId 用户ID
     * @param status 订单状态（可选参数）
     * @return 包含订单列表的Result对象
     */
    @GetMapping("/userOrders")
    public Result<List<Orders>> getUserOrders(@RequestParam Long userId, @RequestParam(required = false) Integer status) {
        List<Orders> orders = orderService.getUserOrders(userId, status);
        return Result.success(orders);
    }

    /**
     * 获取订单详情接口
     * 根据订单ID查询订单及其详细信息
     * @param id 订单ID
     * @return 包含订单和订单详情的Result对象
     */
    @GetMapping("/detail/{id}")
    public Result<Map<String, Object>> getOrderDetail(@PathVariable Long id) {
        Orders order = orderService.getOrderDetail(id);
        LambdaQueryWrapper<OrderDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OrderDetail::getOrderId, id);
        List<OrderDetail> orderDetails = orderDetailMapper.selectList(queryWrapper);
        
        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        result.put("orderDetails", orderDetails);
        
        return Result.success(result);
    }

}
