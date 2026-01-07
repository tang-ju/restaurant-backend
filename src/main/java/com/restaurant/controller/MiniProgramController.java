package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.restaurant.common.Result;
import com.restaurant.entity.Category;
import com.restaurant.entity.Dish;
import com.restaurant.service.CategoryService;
import com.restaurant.service.DishService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 小程序端控制器
 * 处理小程序端的相关接口，包括菜品列表、分类列表等功能
 */
@Slf4j
@RestController
@RequestMapping("/mini")
public class MiniProgramController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishService dishService;

    /**
     * 获取所有分类接口
     * 按排序序号升序返回所有上架的分类
     * @return 包含分类列表的Result对象
     */
    @GetMapping("/category/list")
    public Result<List<Category>> categoryList() {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Category::getStatus, 1);
        queryWrapper.orderByAsc(Category::getSortOrder);
        List<Category> categories = categoryService.list(queryWrapper);
        return Result.success(categories);
    }

    /**
     * 获取菜品列表接口
     * 返回所有上架的菜品
     * @return 包含菜品列表的Result对象
     */
    @GetMapping("/dish/list")
    public Result<List<Dish>> dishList() {
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Dish::getStatus, 1);
        queryWrapper.orderByAsc(Dish::getCategoryId);
        List<Dish> dishes = dishService.list(queryWrapper);
        return Result.success(dishes);
    }

    /**
     * 根据分类ID获取菜品列表接口
     * @param categoryId 分类ID
     * @return 包含菜品列表的Result对象
     */
    @GetMapping("/dish/list/{categoryId}")
    public Result<List<Dish>> dishListByCategory(@PathVariable Long categoryId) {
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Dish::getCategoryId, categoryId);
        queryWrapper.eq(Dish::getStatus, 1);
        queryWrapper.orderByDesc(Dish::getCreateTime);
        List<Dish> dishes = dishService.list(queryWrapper);
        return Result.success(dishes);
    }
}
