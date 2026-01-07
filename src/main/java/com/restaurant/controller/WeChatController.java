package com.restaurant.controller;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.restaurant.common.Result;
import com.restaurant.entity.User;
import com.restaurant.service.UserService;
import com.restaurant.service.WeChatMiniAppService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 微信小程序控制器
 * 处理微信小程序相关的接口，包括登录、获取手机号等功能
 */
@Slf4j
@RestController
@RequestMapping("/wechat")
public class WeChatController {

    @Autowired
    private WeChatMiniAppService weChatMiniAppService;

    @Autowired
    private UserService userService;

    /**
     * 微信小程序登录接口
     * 通过微信code获取openId，并创建或更新用户信息
     * @param request 包含code、nickName、avatarUrl的请求参数
     * @return 包含用户信息的Result对象
     */
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, String> request) {
        String code = request.get("code");
        String nickName = request.get("nickName");
        String avatarUrl = request.get("avatarUrl");

        log.info("微信小程序登录请求，code: {}, nickName: {}", code, nickName);

        try {
            String openId = weChatMiniAppService.getOpenId(code);
            
            User user = userService.login(openId, nickName, avatarUrl);
            
            Map<String, Object> data = new HashMap<>();
            data.put("userId", user.getId());
            data.put("openId", user.getOpenId());
            data.put("nickName", user.getNickName());
            data.put("avatarUrl", user.getAvatarUrl());
            data.put("phone", user.getPhone());
            
            return Result.success(data);
        } catch (Exception e) {
            log.error("微信登录失败", e);
            return Result.error("登录失败: " + e.getMessage());
        }
    }

    /**
     * 获取微信手机号接口
     * 通过微信code获取用户手机号，并更新到用户信息中
     * @param request 包含code、userId的请求参数
     * @return 包含手机号的Result对象
     */
    @PostMapping("/getPhoneNumber")
    public Result<String> getPhoneNumber(@RequestBody Map<String, String> request) {
        String code = request.get("code");
        Long userId = Long.valueOf(request.get("userId"));

        log.info("获取微信手机号请求，userId: {}, code: {}", userId, code);

        try {
            JSONObject response = weChatMiniAppService.getPhoneNumber(code);
            String phoneNumber = response.getString("phone_info");
            
            userService.updatePhone(userId, phoneNumber);
            
            return Result.success(phoneNumber);
        } catch (Exception e) {
            log.error("获取手机号失败", e);
            return Result.error("获取手机号失败: " + e.getMessage());
        }
    }
}