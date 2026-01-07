package com.restaurant.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.restaurant.common.Result;
import com.restaurant.entity.Admin;
import com.restaurant.entity.Category;
import com.restaurant.entity.Dish;
import com.restaurant.entity.OrderDetail;
import com.restaurant.entity.Orders;
import com.restaurant.entity.Setmeal;
import com.restaurant.entity.User;
import com.restaurant.mapper.OrderDetailMapper;
import com.restaurant.service.AdminService;
import com.restaurant.service.CategoryService;
import com.restaurant.service.DishService;
import com.restaurant.service.OrderService;
import com.restaurant.service.SetmealService;
import com.restaurant.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * 管理后台控制器
 * 处理管理后台相关的接口，包括管理员登录、分类管理、菜品管理、套餐管理、订单管理、用户管理等功能
 */
@Slf4j
@RestController
@RequestMapping("/admin")
public class AdminController {

    @Value("${file.upload.path}")
    private String uploadPath;

    @Value("${file.upload.url-prefix}")
    private String urlPrefix;

    @Autowired
    private AdminService adminService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private DishService dishService;

    @Autowired
    private SetmealService setmealService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderDetailMapper orderDetailMapper;

    @Autowired
    private UserService userService;

    /**
     * 管理员登录接口
     * 根据用户名和密码进行管理员登录验证
     * @param admin 包含username和password的管理员信息
     * @return 包含登录管理员信息的Result对象
     */
    @PostMapping("/login")
    public Result<Admin> login(@RequestBody Admin admin) {
        log.info("管理员登录：{}", admin.getUsername());
        Admin loginAdmin = adminService.login(admin.getUsername(), admin.getPassword());
        return Result.success(loginAdmin);
    }

    /**
     * 分页查询分类接口
     * 按排序序号升序分页返回分类列表
     * @param page 页码，默认为1
     * @param pageSize 每页大小，默认为10
     * @return 包含分页分类数据的Result对象
     */
    @GetMapping("/category/page")
    public Result<Page<Category>> categoryPage(@RequestParam(defaultValue = "1") Integer page,
                                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Category> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByAsc(Category::getSortOrder);
        categoryService.page(pageInfo, queryWrapper);
        return Result.success(pageInfo);
    }

    /**
     * 查询所有分类接口
     * 按排序序号升序返回所有分类
     * @return 包含分类列表的Result对象
     */
    @GetMapping("/category/list")
    public Result<List<Category>> categoryList() {
        LambdaQueryWrapper<Category> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByAsc(Category::getSortOrder);
        List<Category> categories = categoryService.list(queryWrapper);
        return Result.success(categories);
    }

    /**
     * 新增分类接口
     * 创建新的菜品分类
     * @param category 分类信息
     * @return 包含操作结果的Result对象
     */
    @PostMapping("/category")
    public Result<String> addCategory(@RequestBody Category category) {
        categoryService.save(category);
        return Result.success();
    }

    /**
     * 修改分类接口
     * 更新已有的分类信息
     * @param category 分类信息
     * @return 包含操作结果的Result对象
     */
    @PutMapping("/category")
    public Result<String> updateCategory(@RequestBody Category category) {
        categoryService.updateById(category);
        return Result.success();
    }

    /**
     * 删除分类接口
     * 根据分类ID删除分类
     * @param id 分类ID
     * @return 包含操作结果的Result对象
     */
    @DeleteMapping("/category/{id}")
    public Result<String> deleteCategory(@PathVariable Long id) {
        categoryService.removeById(id);
        return Result.success();
    }

    /**
     * 分页查询菜品接口
     * 支持按分类ID和菜品名称进行筛选，按创建时间降序分页返回菜品列表
     * @param page 页码，默认为1
     * @param pageSize 每页大小，默认为10
     * @param categoryId 分类ID（可选）
     * @param name 菜品名称（可选）
     * @return 包含分页菜品数据的Result对象
     */
    @GetMapping("/dish/page")
    public Result<Page<Dish>> dishPage(@RequestParam(defaultValue = "1") Integer page,
                                        @RequestParam(defaultValue = "10") Integer pageSize,
                                        @RequestParam(required = false) Long categoryId,
                                        @RequestParam(required = false) String name) {
        Page<Dish> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<Dish> queryWrapper = new LambdaQueryWrapper<>();
        if (categoryId != null) {
            queryWrapper.eq(Dish::getCategoryId, categoryId);
        }
        if (name != null && !name.isEmpty()) {
            queryWrapper.like(Dish::getName, name);
        }
        queryWrapper.orderByDesc(Dish::getCreateTime);
        dishService.page(pageInfo, queryWrapper);
        return Result.success(pageInfo);
    }

    /**
     * 新增菜品接口
     * 创建新的菜品
     * @param dish 菜品信息
     * @return 包含操作结果的Result对象
     */
    @PostMapping("/dish")
    public Result<String> addDish(@RequestBody Dish dish) {
        dishService.save(dish);
        return Result.success();
    }

    /**
     * 修改菜品接口
     * 更新已有的菜品信息
     * @param dish 菜品信息
     * @return 包含操作结果的Result对象
     */
    @PutMapping("/dish")
    public Result<String> updateDish(@RequestBody Dish dish) {
        dishService.updateById(dish);
        return Result.success();
    }

    /**
     * 删除菜品接口
     * 根据菜品ID删除菜品
     * @param id 菜品ID
     * @return 包含操作结果的Result对象
     */
    @DeleteMapping("/dish/{id}")
    public Result<String> deleteDish(@PathVariable Long id) {
        dishService.removeById(id);
        return Result.success();
    }

    /**
     * 分页查询套餐接口
     * 按创建时间降序分页返回套餐列表
     * @param page 页码，默认为1
     * @param pageSize 每页大小，默认为10
     * @return 包含分页套餐数据的Result对象
     */
    @GetMapping("/setmeal/page")
    public Result<Page<Setmeal>> setmealPage(@RequestParam(defaultValue = "1") Integer page,
                                              @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<Setmeal> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<Setmeal> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByDesc(Setmeal::getCreateTime);
        setmealService.page(pageInfo, queryWrapper);
        return Result.success(pageInfo);
    }

    /**
     * 新增套餐接口
     * 创建新的套餐
     * @param setmeal 套餐信息
     * @return 包含操作结果的Result对象
     */
    @PostMapping("/setmeal")
    public Result<String> addSetmeal(@RequestBody Setmeal setmeal) {
        setmealService.save(setmeal);
        return Result.success();
    }

    /**
     * 修改套餐接口
     * 更新已有的套餐信息
     * @param setmeal 套餐信息
     * @return 包含操作结果的Result对象
     */
    @PutMapping("/setmeal")
    public Result<String> updateSetmeal(@RequestBody Setmeal setmeal) {
        setmealService.updateById(setmeal);
        return Result.success();
    }

    /**
     * 删除套餐接口
     * 根据套餐ID删除套餐
     * @param id 套餐ID
     * @return 包含操作结果的Result对象
     */
    @DeleteMapping("/setmeal/{id}")
    public Result<String> deleteSetmeal(@PathVariable Long id) {
        setmealService.removeById(id);
        return Result.success();
    }

    /**
     * 分页查询订单接口
     * 支持按订单状态和订单号进行筛选，按下单时间降序分页返回订单列表
     * @param page 页码，默认为1
     * @param pageSize 每页大小，默认为10
     * @param status 订单状态（可选）
     * @param number 订单号（可选）
     * @return 包含分页订单数据的Result对象
     */
    @GetMapping("/order/page")
    public Result<Page<Orders>> orderPage(@RequestParam(defaultValue = "1") Integer page,
                                           @RequestParam(defaultValue = "10") Integer pageSize,
                                           @RequestParam(required = false) Integer status,
                                           @RequestParam(required = false) String number) {
        Page<Orders> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<Orders> queryWrapper = new LambdaQueryWrapper<>();
        if (status != null) {
            queryWrapper.eq(Orders::getStatus, status);
        }
        if (number != null && !number.isEmpty()) {
            queryWrapper.like(Orders::getNumber, number);
        }
        queryWrapper.orderByDesc(Orders::getOrderTime);
        orderService.page(pageInfo, queryWrapper);
        return Result.success(pageInfo);
    }

    /**
     * 获取订单详情接口
     * 根据订单ID查询订单及其详细信息
     * @param id 订单ID
     * @return 包含订单和订单详情的Result对象
     */
    @GetMapping("/order/detail/{id}")
    public Result<Map<String, Object>> getOrderDetail(@PathVariable Long id) {
        Orders order = orderService.getById(id);
        LambdaQueryWrapper<OrderDetail> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(OrderDetail::getOrderId, id);
        List<OrderDetail> orderDetails = orderDetailMapper.selectList(queryWrapper);
        
        Map<String, Object> result = new HashMap<>();
        result.put("order", order);
        result.put("orderDetails", orderDetails);
        
        return Result.success(result);
    }

    /**
     * 更新订单状态接口
     * 根据订单ID更新订单状态
     * @param orderId 订单ID
     * @param status 订单状态
     * @return 包含操作结果的Result对象
     */
    @PutMapping("/order/status")
    public Result<String> updateOrderStatus(@RequestParam Long orderId, @RequestParam Integer status) {
        orderService.updateOrderStatus(orderId, status);
        return Result.success();
    }

    /**
     * 分页查询用户接口
     * 按创建时间降序分页返回用户列表
     * @param page 页码，默认为1
     * @param pageSize 每页大小，默认为10
     * @return 包含分页用户数据的Result对象
     */
    @GetMapping("/user/page")
    public Result<Page<User>> userPage(@RequestParam(defaultValue = "1") Integer page,
                                         @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<User> pageInfo = new Page<>(page, pageSize);
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByDesc(User::getCreateTime);
        userService.page(pageInfo, queryWrapper);
        return Result.success(pageInfo);
    }

    /**
     * 文件上传接口
     * 上传图片文件并返回访问URL
     * @param file 上传的文件
     * @return 包含文件访问URL的Result对象
     */
    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return Result.error("文件不能为空");
            }

            String originalFilename = file.getOriginalFilename();
            String suffix = originalFilename.substring(originalFilename.lastIndexOf("."));
            String filename = UUID.randomUUID().toString() + suffix;

            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            File destFile = new File(uploadDir, filename);
            file.transferTo(destFile);

            String fileUrl = "/uploads/" + filename;
            return Result.success(fileUrl);
        } catch (IOException e) {
            log.error("文件上传失败", e);
            return Result.error("文件上传失败");
        }
    }

}
