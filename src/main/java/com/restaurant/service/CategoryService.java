package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.entity.Category;

import java.util.List;

/**
 * 分类服务接口
 * 提供分类相关的业务操作
 */
public interface CategoryService extends IService<Category> {

    /**
     * 获取所有分类列表
     * @return 分类列表
     */
    List<Category> getAllCategories();

    /**
     * 获取所有上架分类列表
     * @return 上架分类列表
     */
    List<Category> getActiveCategories();

}
