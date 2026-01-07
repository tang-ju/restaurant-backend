package com.restaurant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.Dish;
import com.restaurant.mapper.DishMapper;
import com.restaurant.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 菜品服务实现类
 * 提供菜品查询、搜索等功能
 */
@Service
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish> implements DishService {

    /**
     * 根据分类ID获取菜品列表
     * 按销量降序排列
     * 
     * @param categoryId 分类ID
     * @return 菜品列表
     */
    @Override
    public List<Dish> getDishesByCategory(Long categoryId) {
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        if (categoryId != null) {
            queryWrapper.eq(Dish::getCategoryId, categoryId);
        }
        queryWrapper.orderByDesc(Dish::getSales);
        return this.list(queryWrapper);
    }

    /**
     * 搜索菜品
     * 根据菜品名称模糊搜索，只返回上架的菜品
     * 
     * @param keyword 搜索关键词
     * @return 菜品列表
     */
    @Override
    public List<Dish> searchDishes(String keyword) {
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.like(Dish::getName, keyword);
        queryWrapper.eq(Dish::getStatus, 1);
        return this.list(queryWrapper);
    }

    /**
     * 获取指定分类下的上架菜品列表
     * 按销量降序排列
     * 
     * @param categoryId 分类ID
     * @return 上架菜品列表
     */
    @Override
    public List<Dish> getActiveDishesByCategory(Long categoryId) {
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        if (categoryId != null) {
            queryWrapper.eq(Dish::getCategoryId, categoryId);
        }
        queryWrapper.eq(Dish::getStatus, 1);
        queryWrapper.orderByDesc(Dish::getSales);
        return this.list(queryWrapper);
    }

    /**
     * 获取所有上架菜品列表
     * 按销量降序排列
     * 
     * @return 上架菜品列表
     */
    @Override
    public List<Dish> getActiveDishes() {
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Dish::getStatus, 1);
        queryWrapper.orderByDesc(Dish::getSales);
        return this.list(queryWrapper);
    }

}
