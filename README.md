# robot-dianshang-xuanpin

> 🛒 **自助选品机器人** —— 面向 Temu 电商平台的智能选品工具

## 项目简介

本项目是一个基于 Spring Boot 的开源项目，旨在为 Temu 电商平台提供自动化的智能选品功能。通过数据采集、分析和智能算法，帮助商家快速筛选出有潜力的商品。

## 技术栈

| 技术 | 版本 | 说明 |
|------|------|------|
| Java | 1.8 | 开发语言 |
| Spring Boot | 2.7.18 | 基础框架 |
| MyBatis-Plus | 3.5.3.1 | ORM 框架 |
| MySQL | 8.0 | 数据库 |
| Druid | 1.2.20 | 数据库连接池 |
| Hutool | 5.8.25 | 工具类库 |
| OkHttp | 4.12.0 | HTTP 客户端 |
| Lombok | - | 代码简化 |

## 项目结构

```
robot-dianshangxuanpin
├── src/main/java/com/robot/xuanpin/
│   ├── RobotXuanpinApplication.java    # 启动类
│   ├── common/
│   │   └── Result.java                 # 统一响应结果
│   ├── config/
│   │   ├── MyBatisPlusConfig.java      # MyBatis-Plus 配置
│   │   └── TemuConfig.java             # Temu 平台配置
│   ├── controller/
│   │   └── ProductSelectionController.java  # 选品接口
│   ├── entity/
│   │   └── ProductSelection.java       # 选品记录实体
│   ├── handler/
│   │   └── GlobalExceptionHandler.java # 全局异常处理
│   ├── mapper/
│   │   └── ProductSelectionMapper.java # 选品 Mapper
│   └── service/
│       ├── ProductSelectionService.java      # 选品服务接口
│       └── impl/
│           └── ProductSelectionServiceImpl.java  # 选品服务实现
└── src/main/resources/
    ├── application.yml                 # 主配置
    └── application-dev.yml             # 开发环境配置
```

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+

### 1. 创建数据库

```sql
CREATE DATABASE IF NOT EXISTS robot_xuanpin
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_general_ci;
```

### 2. 修改配置

编辑 `src/main/resources/application-dev.yml`，修改数据库连接信息和 Temu API 配置。

### 3. 启动项目

```bash
mvn clean package -DskipTests
java -jar target/dianshang-xuanpin-1.0.0-SNAPSHOT.jar
```

或者直接使用 Maven 插件：

```bash
mvn spring-boot:run
```

### 4. 访问接口

启动后访问：`http://localhost:8080/api/selection/list`

## API 接口

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /api/selection/execute | 执行智能选品 |
| GET | /api/selection/list | 获取选品列表 |
| GET | /api/selection/{id} | 获取选品详情 |

## 开源协议

本项目采用 MIT 协议开源。

## 待办事项

- [ ] 接入 Temu 开放平台 API
- [ ] 实现商品数据采集模块
- [ ] 实现智能选品算法
- [ ] 添加数据可视化看板
- [ ] 支持多店铺管理
