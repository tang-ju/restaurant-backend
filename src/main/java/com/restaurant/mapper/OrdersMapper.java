package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.Orders;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单数据访问层接口
 * 提供订单数据的CRUD操作
 */
@Mapper
public interface OrdersMapper extends BaseMapper<Orders> {

}
