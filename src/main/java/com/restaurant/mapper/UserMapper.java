package com.restaurant.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.restaurant.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户数据访问层接口
 * 提供用户数据的CRUD操作
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

}
