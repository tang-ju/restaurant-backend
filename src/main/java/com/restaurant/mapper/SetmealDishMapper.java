package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.SetmealDish;
import org.apache.ibatis.annotations.Mapper;

/**
 * 套餐菜品关联数据访问层接口
 * 提供套餐菜品关联数据的CRUD操作
 */
@Mapper
public interface SetmealDishMapper extends BaseMapper<SetmealDish> {

}
