package com.robot.xuanpin.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis-Plus 配置
 *
 * @author robot-xuanpin
 */
@Configuration
@MapperScan("com.robot.xuanpin.mapper")
public class MyBatisPlusConfig {
}
