package com.restaurant.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

/**
 * Jackson 配置类，用于处理日期时间序列化
 */
@Configuration
public class JacksonConfig {

    /**
     * 配置ObjectMapper
     * 注册JavaTimeModule以支持Java 8日期时间类型，禁用日期时间戳格式
     * 
     * @param builder Jackson2ObjectMapperBuilder构建器
     * @return 配置好的ObjectMapper实例
     */
    @Bean
    @Primary
    public ObjectMapper objectMapper(Jackson2ObjectMapperBuilder builder) {
        ObjectMapper mapper = builder.build();
        mapper.registerModule(new JavaTimeModule());
        // 禁用将日期写为时间戳的设置，确保日期格式正确序列化
        mapper.disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }
}