package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.entity.Setmeal;

import java.util.List;

/**
 * 套餐服务接口
 * 提供套餐相关的业务操作
 */
public interface SetmealService extends IService<Setmeal> {

    /**
     * 获取所有套餐列表
     * @return 套餐列表
     */
    List<Setmeal> getAllSetmeals();

    /**
     * 获取所有上架套餐列表
     * @return 上架套餐列表
     */
    List<Setmeal> getActiveSetmeals();

}
