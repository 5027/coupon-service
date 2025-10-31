-- 优惠券服务数据库初始化脚本

-- 创建数据库
CREATE DATABASE IF NOT EXISTS coupon_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE coupon_db;

-- 创建活动表
CREATE TABLE IF NOT EXISTS activity (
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
    INDEX idx_activity_type (activity_type),
    INDEX idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='活动表';

-- 创建优惠券表
CREATE TABLE IF NOT EXISTS coupon (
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
    INDEX idx_coupon_code (coupon_code),
    INDEX idx_expire_time (expire_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优惠券表';

-- 插入测试数据
INSERT INTO activity (activity_name, activity_type, status, start_time, end_time, total_stock, remain_stock, limit_per_user)
VALUES 
('新人专享礼包', 1, 1, '2024-01-01 00:00:00', '2024-12-31 23:59:59', 10000, 10000, 1),
('双十一大促', 2, 1, '2024-11-01 00:00:00', '2024-11-11 23:59:59', 50000, 50000, 3),
('春节特惠活动', 3, 0, '2025-02-01 00:00:00', '2025-02-15 23:59:59', 30000, 30000, 2);

