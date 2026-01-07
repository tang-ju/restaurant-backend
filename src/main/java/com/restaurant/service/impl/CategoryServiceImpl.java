package com.restaurant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.Category;
import com.restaurant.mapper.CategoryMapper;
import com.restaurant.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 分类服务实现类
 * 提供分类查询功能
 */
@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    /**
     * 获取所有分类列表
     * 按排序字段升序排列
     * 
     * @return 分类列表
     */
    @Override
    public List<Category> getAllCategories() {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByAsc(Category::getSortOrder);
        return this.list(queryWrapper);
    }

    /**
     * 获取所有上架分类列表
     * 按排序字段升序排列
     * 
     * @return 上架分类列表
     */
    @Override
    public List<Category> getActiveCategories() {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Category::getStatus, 1);
        queryWrapper.orderByAsc(Category::getSortOrder);
        return this.list(queryWrapper);
    }

}
