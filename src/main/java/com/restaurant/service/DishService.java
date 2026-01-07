package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.entity.Dish;

import java.util.List;

/**
 * 菜品服务接口
 * 提供菜品相关的业务操作
 */
public interface DishService extends IService<Dish> {

    /**
     * 根据分类ID获取菜品列表
     * @param categoryId 分类ID
     * @return 菜品列表
     */
    List<Dish> getDishesByCategory(Long categoryId);

    /**
     * 搜索菜品
     * @param keyword 搜索关键词
     * @return 菜品列表
     */
    List<Dish> searchDishes(String keyword);

    /**
     * 获取指定分类下的上架菜品列表
     * @param categoryId 分类ID
     * @return 上架菜品列表
     */
    List<Dish> getActiveDishesByCategory(Long categoryId);

    /**
     * 获取所有上架菜品列表
     * @return 上架菜品列表
     */
    List<Dish> getActiveDishes();

}
