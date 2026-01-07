package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.RestaurantInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 餐厅信息数据访问层接口
 * 提供餐厅信息数据的CRUD操作
 */
@Mapper
public interface RestaurantInfoMapper extends BaseMapper<RestaurantInfo> {

}
