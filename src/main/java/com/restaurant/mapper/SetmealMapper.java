package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.Setmeal;
import org.apache.ibatis.annotations.Mapper;

/**
 * 套餐数据访问层接口
 * 提供套餐数据的CRUD操作
 */
@Mapper
public interface SetmealMapper extends BaseMapper<Setmeal> {

}
