package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.Category;
import org.apache.ibatis.annotations.Mapper;

/**
 * 分类数据访问层接口
 * 提供分类数据的CRUD操作
 */
@Mapper
public interface CategoryMapper extends BaseMapper<Category> {

}
