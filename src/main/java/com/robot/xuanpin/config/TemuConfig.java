package com.robot.xuanpin.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Temu 平台配置
 *
 * @author robot-xuanpin
 */
@Data
@Configuration
@ConfigurationProperties(prefix = "temu")
public class TemuConfig {

    /** API 基础地址 */
    private String apiBaseUrl;

    /** 应用密钥 */
    private String appKey;

    /** 应用密钥 */
    private String appSecret;

    /** 请求超时（毫秒） */
    private Integer timeout;
}
