package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.Dish;
import org.apache.ibatis.annotations.Mapper;

/**
 * 菜品数据访问层接口
 * 提供菜品数据的CRUD操作
 */
@Mapper
public interface DishMapper extends BaseMapper<Dish> {

}
