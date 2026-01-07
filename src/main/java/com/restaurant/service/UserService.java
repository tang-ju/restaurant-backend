package com.restaurant.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.restaurant.entity.User;

/**
 * 用户服务接口
 * 提供用户相关的业务操作
 */
public interface UserService extends IService<User> {

    /**
     * 用户登录
     * @param openId 微信openId
     * @param nickName 用户昵称
     * @param avatarUrl 用户头像URL
     * @return 登录成功的用户信息
     */
    User login(String openId, String nickName, String avatarUrl);

    /**
     * 根据用户ID获取用户信息
     * @param id 用户ID
     * @return 用户信息
     */
    User getUserById(Long id);

    /**
     * 更新用户手机号
     * @param userId 用户ID
     * @param phone 手机号
     */
    void updatePhone(Long userId, String phone);

}
