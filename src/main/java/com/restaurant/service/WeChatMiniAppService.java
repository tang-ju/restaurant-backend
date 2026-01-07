package com.restaurant.service;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.restaurant.config.WeChatMiniAppConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

/**
 * 微信小程序服务类
 * 提供微信小程序登录和获取手机号等功能
 */
@Slf4j
@Service
public class WeChatMiniAppService {

    @Autowired
    private WeChatMiniAppConfig weChatMiniAppConfig;

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String JS_CODE_TO_SESSION_URL = "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code";

    /**
     * 根据微信登录code获取用户openId
     * @param code 微信登录code
     * @return 用户openId
     */
    public String getOpenId(String code) {
        String url = String.format(JS_CODE_TO_SESSION_URL, 
            weChatMiniAppConfig.getAppId(), 
            weChatMiniAppConfig.getAppSecret(), 
            code);
        
        log.info("请求微信登录接口，URL: {}", url);
        
        try {
            String response = restTemplate.getForObject(url, String.class);
            log.info("微信登录响应: {}", response);
            
            JSONObject jsonObject = JSON.parseObject(response);
            
            if (jsonObject.containsKey("errcode")) {
                Integer errcode = jsonObject.getInteger("errcode");
                String errmsg = jsonObject.getString("errmsg");
                log.error("微信登录失败，错误码: {}, 错误信息: {}", errcode, errmsg);
                throw new RuntimeException("微信登录失败: " + errmsg);
            }
            
            String openid = jsonObject.getString("openid");
            String sessionKey = jsonObject.getString("session_key");
            
            log.info("获取微信openid成功: {}", openid);
            
            return openid;
        } catch (Exception e) {
            log.error("微信登录异常", e);
            throw new RuntimeException("微信登录异常: " + e.getMessage());
        }
    }

    /**
     * 根据微信code获取用户手机号
     * @param code 微信code
     * @return 包含手机号信息的JSON对象
     */
    public JSONObject getPhoneNumber(String code) {
        String url = String.format(JS_CODE_TO_SESSION_URL, 
            weChatMiniAppConfig.getAppId(), 
            weChatMiniAppConfig.getAppSecret(), 
            code);
        
        log.info("请求微信手机号接口，URL: {}", url);
        
        try {
            String response = restTemplate.getForObject(url, String.class);
            log.info("微信手机号响应: {}", response);
            
            JSONObject jsonObject = JSON.parseObject(response);
            
            if (jsonObject.containsKey("errcode")) {
                Integer errcode = jsonObject.getInteger("errcode");
                String errmsg = jsonObject.getString("errmsg");
                log.error("获取手机号失败，错误码: {}, 错误信息: {}", errcode, errmsg);
                throw new RuntimeException("获取手机号失败: " + errmsg);
            }
            
            return jsonObject;
        } catch (Exception e) {
            log.error("获取手机号异常", e);
            throw new RuntimeException("获取手机号异常: " + e.getMessage());
        }
    }
}