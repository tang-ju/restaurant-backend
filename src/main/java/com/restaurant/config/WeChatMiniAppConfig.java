package com.restaurant.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * 微信小程序配置类
 * 从配置文件中读取微信小程序相关配置
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "wechat.miniapp")
public class WeChatMiniAppConfig {

    /**
     * 微信小程序AppID
     */
    private String appId;

    /**
     * 微信小程序AppSecret
     */
    private String appSecret;

    /**
     * 消息数据格式
     */
    private String msgDataFormat;

}