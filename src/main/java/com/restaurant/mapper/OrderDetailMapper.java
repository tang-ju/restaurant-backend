package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.OrderDetail;
import org.apache.ibatis.annotations.Mapper;

/**
 * 订单详情数据访问层接口
 * 提供订单详情数据的CRUD操作
 */
@Mapper
public interface OrderDetailMapper extends BaseMapper<OrderDetail> {

}
