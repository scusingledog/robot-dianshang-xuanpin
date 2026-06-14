package com.robot.xuanpin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 自助选品机器人 - 启动类
 * 面向 Temu 电商平台，提供智能选品功能
 *
 * @author robot-xuanpin
 */
@SpringBootApplication
public class RobotXuanpinApplication {

    public static void main(String[] args) {
        SpringApplication.run(RobotXuanpinApplication.class, args);
        System.out.println("========================================");
        System.out.println("  自助选品机器人启动成功！");
        System.out.println("  面向平台: Temu");
        System.out.println("========================================");
    }
}
