package com.restaurant.controller;

import com.restaurant.common.Result;
import com.restaurant.entity.Dish;
import com.restaurant.service.CategoryService;
import com.restaurant.service.DishService;
import com.restaurant.service.SetmealService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 菜品管理控制器
 * 处理菜品相关的接口，包括获取菜品列表、分页查询、根据分类获取菜品、搜索菜品、获取菜品详情等功能
 */
@Slf4j
@RestController
@RequestMapping("/dish")
public class DishController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishService dishService;

    @Autowired
    private SetmealService setmealService;

    /**
     * 获取菜品列表接口
     * 返回所有启用的菜品
     * @return 包含菜品列表的Result对象
     */
    @GetMapping("/list")
    public Result<List<Dish>> getDishList() {
        List<Dish> dishes = dishService.getActiveDishes();
        return Result.success(dishes);
    }

    /**
     * 分页获取菜品列表接口
     * 分页返回所有启用的菜品
     * @param page 页码，默认为1
     * @param pageSize 每页大小，默认为10
     * @return 包含分页菜品数据的Result对象
     */
    @GetMapping("/page")
    public Result<Map<String, Object>> getDishPage(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer pageSize) {
        List<Dish> dishes = dishService.getActiveDishes();
        int start = (page - 1) * pageSize;
        int end = Math.min(start + pageSize, dishes.size());
        List<Dish> pageData = dishes.subList(start, end);
        Map<String, Object> result = new HashMap<>();
        result.put("records", pageData);
        result.put("total", dishes.size());
        result.put("page", page);
        result.put("pageSize", pageSize);
        return Result.success(result);
    }

    /**
     * 根据分类获取菜品接口
     * 根据分类ID返回该分类下所有启用的菜品
     * @param categoryId 分类ID
     * @return 包含菜品列表的Result对象
     */
    @GetMapping("/category/{categoryId}")
    public Result<List<Dish>> getDishesByCategory(@PathVariable Long categoryId) {
        List<Dish> dishes = dishService.getActiveDishesByCategory(categoryId);
        return Result.success(dishes);
    }

    /**
     * 搜索菜品接口
     * 根据关键词搜索菜品
     * @param keyword 搜索关键词
     * @return 包含菜品列表的Result对象
     */
    @GetMapping("/search")
    public Result<List<Dish>> searchDishes(@RequestParam String keyword) {
        List<Dish> dishes = dishService.searchDishes(keyword);
        return Result.success(dishes);
    }

    /**
     * 获取菜品详情接口
     * 根据菜品ID查询菜品详细信息
     * @param id 菜品ID
     * @return 包含菜品信息的Result对象
     */
    @GetMapping("/{id}")
    public Result<Dish> getDishById(@PathVariable Long id) {
        Dish dish = dishService.getById(id);
        return Result.success(dish);
    }

}
