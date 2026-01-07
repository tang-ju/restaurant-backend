package com.restaurant.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.restaurant.entity.User;
import com.restaurant.mapper.UserMapper;
import com.restaurant.service.UserService;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 * 提供用户登录、查询、更新等功能
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    /**
     * 用户登录
     * 根据openId查询用户，如果不存在则创建新用户，存在则更新用户信息
     * 
     * @param openId 微信openId
     * @param nickName 用户昵称
     * @param avatarUrl 用户头像URL
     * @return 用户信息
     */
    @Override
    public User login(String openId, String nickName, String avatarUrl) {
        // 根据openId查询用户
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getOpenId, openId);
        User user = this.getOne(queryWrapper);
        
        // 用户不存在，创建新用户
        if (user == null) {
            user = new User();
            user.setOpenId(openId);
            user.setNickName(nickName);
            user.setAvatarUrl(avatarUrl);
            this.save(user);
        } else {
            // 用户存在，更新昵称和头像
            if (nickName != null) {
                user.setNickName(nickName);
            }
            if (avatarUrl != null) {
                user.setAvatarUrl(avatarUrl);
            }
            this.updateById(user);
        }
        
        return user;
    }

    /**
     * 根据用户ID查询用户
     * 
     * @param id 用户ID
     * @return 用户信息
     */
    @Override
    public User getUserById(Long id) {
        return this.getById(id);
    }

    /**
     * 更新用户手机号
     * 
     * @param userId 用户ID
     * @param phone 手机号
     */
    @Override
    public void updatePhone(Long userId, String phone) {
        User user = new User();
        user.setId(userId);
        user.setPhone(phone);
        this.updateById(user);
    }

}
