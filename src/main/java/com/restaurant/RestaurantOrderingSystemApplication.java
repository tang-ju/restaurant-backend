package com.restaurant;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.flyway.FlywayAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.liquibase.LiquibaseAutoConfiguration;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(exclude = {
    FlywayAutoConfiguration.class,
    LiquibaseAutoConfiguration.class
})
@EnableScheduling
@MapperScan("com.restaurant.mapper")
public class RestaurantOrderingSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestaurantOrderingSystemApplication.class, args);
    }

}
