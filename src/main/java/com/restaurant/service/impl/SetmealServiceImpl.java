package com.restaurant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.Setmeal;
import com.restaurant.mapper.SetmealMapper;
import com.restaurant.service.SetmealService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 套餐服务实现类
 * 提供套餐查询功能
 */
@Service
public class SetmealServiceImpl extends ServiceImpl<SetmealMapper, Setmeal> implements SetmealService {

    /**
     * 获取所有套餐列表
     * 
     * @return 套餐列表
     */
    @Override
    public List<Setmeal> getAllSetmeals() {
        return this.list();
    }

    /**
     * 获取所有上架套餐列表
     * 按销量降序排列
     * 
     * @return 上架套餐列表
     */
    @Override
    public List<Setmeal> getActiveSetmeals() {
        LambdaQueryWrapper<Setmeal> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Setmeal::getStatus, 1);
        queryWrapper.orderByDesc(Setmeal::getSales);
        return this.list(queryWrapper);
    }

}
