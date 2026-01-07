package com.restaurant.controller;

import com.restaurant.common.Result;
import com.restaurant.entity.User;
import com.restaurant.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 * 处理用户相关的接口，包括登录、获取用户信息、更新手机号等功能
 */
@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录接口
     * 根据openId、昵称、头像进行用户登录或注册
     * @param user 包含openId、nickName、avatarUrl的用户信息
     * @return 包含登录用户信息的Result对象
     */
    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        log.info("用户登录：{}", user.getNickName());
        User loginUser = userService.login(user.getOpenId(), user.getNickName(), user.getAvatarUrl());
        return Result.success(loginUser);
    }

    /**
     * 获取用户信息接口
     * 根据用户ID查询用户详细信息
     * @param id 用户ID
     * @return 包含用户信息的Result对象
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        return Result.success(user);
    }

    /**
     * 更新用户手机号接口
     * 根据用户ID更新用户的手机号
     * @param userId 用户ID
     * @param phone 手机号
     * @return 包含更新结果的Result对象
     */
    @PutMapping("/updatePhone")
    public Result<String> updatePhone(@RequestParam Long userId, @RequestParam String phone) {
        userService.updatePhone(userId, phone);
        return Result.success("更新成功");
    }

}
