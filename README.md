# 优惠券服务 (Coupon Service)

基于 DDD (领域驱动设计) 的优惠券服务多模块项目

## 项目结构

```
coupon-service (父项目)
├── coupon-provider        # 可部署的应用模块
│   ├── controller        # REST API 入口
│   ├── aspect           # AOP 切面 (日志、权限)
│   ├── config           # Spring/Dubbo/Drools/MyBatis 配置
│   ├── job              # 定时任务
│   └── CouponProviderApplication.java
│
├── coupon-app            # 应用逻辑与服务编排模块
│   ├── service          # 应用服务 (业务流程编排)
│   ├── factory          # 工厂类 (策略模式)
│   └── handler          # 活动处理器 (策略实现)
│
├── coupon-client         # 客户端接口与模型模块
│   ├── request          # API 请求对象
│   ├── response         # API 响应对象
│   ├── dto              # 数据传输对象
│   └── facade           # Dubbo Facade 接口
│
├── coupon-domain         # 领域模型与核心业务模块
│   ├── model            # 领域实体 (Activity, Coupon)
│   ├── repository       # 仓储接口
│   ├── service          # 领域服务
│   └── event            # 领域事件
│
└── coupon-infrastructure # 基础设施实现模块
    ├── persistence      # 仓储实现
    │   ├── mapper      # MyBatis Mapper
    │   ├── po          # 持久化对象
    │   └── impl        # Repository 实现
    ├── external        # 外部服务客户端
    └── utils           # 通用工具类
```

## 技术栈

- **Java 17**
- **Spring Boot 3.1.5**
- **Dubbo 3.2.9** - RPC 框架
- **MyBatis 3.0.3** - 持久层框架
- **Drools 8.44.0** - 规则引擎
- **MySQL 8.0** - 数据库
- **Druid 1.2.20** - 数据库连接池
- **Redisson 3.24.3** - Redis 客户端
- **Hutool 5.8.23** - Java 工具库

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.0+
- Zookeeper 3.8+ (Dubbo 注册中心)

### 数据库初始化

```sql
-- 创建数据库
CREATE DATABASE coupon_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 创建活动表
CREATE TABLE activity (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    activity_name VARCHAR(100) NOT NULL COMMENT '活动名称',
    activity_type INT NOT NULL COMMENT '活动类型：1-新人活动, 2-促销活动, 3-节日活动',
    status INT NOT NULL DEFAULT 0 COMMENT '活动状态：0-未开始, 1-进行中, 2-已结束',
    start_time DATETIME NOT NULL COMMENT '开始时间',
    end_time DATETIME NOT NULL COMMENT '结束时间',
    total_stock INT NOT NULL COMMENT '总库存',
    remain_stock INT NOT NULL COMMENT '剩余库存',
    limit_per_user INT NOT NULL DEFAULT 1 COMMENT '每人限领数量',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否, 1-是',
    INDEX idx_status (status),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动表';

-- 创建优惠券表
CREATE TABLE coupon (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    coupon_code VARCHAR(50) NOT NULL UNIQUE COMMENT '优惠券码',
    coupon_name VARCHAR(100) NOT NULL COMMENT '优惠券名称',
    coupon_type INT NOT NULL COMMENT '优惠券类型：1-满减券, 2-折扣券, 3-代金券',
    discount_amount DECIMAL(10,2) NOT NULL COMMENT '折扣金额/折扣率',
    threshold_amount DECIMAL(10,2) COMMENT '使用门槛',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    activity_id BIGINT NOT NULL COMMENT '活动ID',
    status INT NOT NULL DEFAULT 0 COMMENT '状态：0-未使用, 1-已使用, 2-已过期',
    claim_time DATETIME NOT NULL COMMENT '领取时间',
    use_time DATETIME COMMENT '使用时间',
    expire_time DATETIME NOT NULL COMMENT '过期时间',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted INT NOT NULL DEFAULT 0 COMMENT '是否删除：0-否, 1-是',
    INDEX idx_user_id (user_id),
    INDEX idx_activity_id (activity_id),
    INDEX idx_status (status),
    INDEX idx_expire_time (expire_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优惠券表';
```

### 配置修改

修改 `coupon-provider/src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/coupon_db?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password

dubbo:
  registry:
    address: zookeeper://localhost:2181

spring.data.redis:
  host: localhost
  port: 6379
```

### 构建项目

```bash
# 编译打包
mvn clean package -DskipTests

# 安装到本地仓库
mvn clean install
```

### 运行服务

```bash
# 进入可部署模块
cd coupon-provider

# 运行
java -jar target/coupon-provider-1.0.0-SNAPSHOT.jar
```

或者直接运行启动类：
```bash
mvn spring-boot:run -pl coupon-provider
```

## API 接口

### REST API

- 领取优惠券: `POST /coupon/api/coupon/claim`
- 查询用户优惠券: `GET /coupon/api/coupon/user/{userId}`
- 使用优惠券: `POST /coupon/api/coupon/use`
- 查询活动详情: `GET /coupon/api/activity/{activityId}`
- 创建活动: `POST /coupon/api/activity/create`
- 查询进行中的活动: `GET /coupon/api/activity/active`

### Dubbo RPC

```java
// 服务接口
CouponFacade couponFacade;

// 领取优惠券
CouponClaimResp resp = couponFacade.claimCoupon(request);

// 查询用户优惠券
List<CouponDTO> coupons = couponFacade.getUserCoupons(userId);
```

## 架构特点

### DDD 分层架构

1. **Provider 层**: 对外接口层，提供 REST API 和 Dubbo RPC 接口
2. **App 层**: 应用服务层，负责业务流程编排和服务组合
3. **Domain 层**: 领域模型层，包含核心业务逻辑和领域模型
4. **Infrastructure 层**: 基础设施层，实现数据持久化和外部服务集成
5. **Client 层**: 客户端层，定义对外暴露的接口和 DTO

### 设计模式

- **策略模式**: ActivityHandler 实现不同活动类型的处理逻辑
- **工厂模式**: ActivityHandlerFactory 管理策略实例
- **仓储模式**: Repository 接口隔离领域层和基础设施层
- **事件驱动**: 使用 Spring Event 发布领域事件

### 技术亮点

- **领域驱动设计**: 清晰的分层架构，核心业务逻辑集中在领域层
- **策略模式**: 灵活支持多种活动类型的处理逻辑
- **分布式锁**: 使用 Redisson 实现分布式锁，防止超发
- **定时任务**: 自动处理过期优惠券
- **AOP 切面**: 统一日志记录和异常处理
- **规则引擎**: Drools 支持动态配置业务规则

## 监控与运维

### Druid 监控

访问: http://localhost:8080/coupon/druid/

用户名: admin  
密码: admin

### 日志

日志文件位置: `logs/coupon-service.log`

## 开发计划

- [ ] 完善 Drools 规则引擎集成
- [ ] 添加分布式锁实现
- [ ] 集成消息队列 (RocketMQ/Kafka)
- [ ] 添加单元测试和集成测试
- [ ] 集成监控告警 (Prometheus + Grafana)
- [ ] 完善 API 文档 (Swagger/Knife4j)

## 许可证

MIT License

