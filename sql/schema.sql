create table coupon_db.activity_channel_relation
(
    activity_channel_relation_id bigint auto_increment comment '主键'
        primary key,
    activity_id                  bigint                                    null comment '活动ID',
    promotion_channel_id         bigint                                    null comment '推广渠道ID',
    activity_url                 varchar(255)                              null comment '活动推广链接',
    extend_field                 varchar(500) default ''                   null comment '扩展属性',
    create_time                  timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time                  timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间',
    last_ver                     int                                       null comment '版本号',
    is_valid                     tinyint      default 1                    null comment '是否有效（0-失效 1-有效）'
)
    comment '活动渠道关联表' charset = utf8mb4;

create index idx_activity_id_pc_id
    on coupon_db.activity_channel_relation (activity_id, promotion_channel_id);

create table coupon_db.activity_config
(
    activity_config_id bigint auto_increment comment '主键'
        primary key,
    activity_code      varchar(64)                                null comment '活动编号',
    activity_title     varchar(50)   default ''                   null comment '活动标题',
    activity_type      tinyint                                    null comment '活动类型',
    creator            varchar(50)                                null comment '活动创建人',
    operator           varchar(50)                                null comment '活动操作人',
    env                varchar(16)                                null comment '环境 dev pre publish daily',
    publisher          varchar(50)                                null comment '活动发布人',
    status             tinyint       default 1                    null comment '活动状态（1-待发布 2-进行中 3-已暂停 4-终止 5-过期）',
    start_time         timestamp(3)                               null comment '开始时间',
    end_time           timestamp(3)                               null comment '结束时间',
    publish_time       timestamp(3)                               null comment '发布时间',
    create_time        timestamp(3)  default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time        timestamp(3)  default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间',
    is_valid           tinyint       default 1                    null comment '是否有效',
    last_ver           int           default 1                    null comment '版本号',
    description        varchar(5120) default ''                   null comment '活动的一些描述',
    remark             varchar(500)  default ''                   null comment '活动备注',
    extend_field       varchar(500)  default ''                   null comment '扩展字段列表，json串'
)
    comment '活动配置表' charset = utf8mb4;

create table coupon_db.activity_record
(
    activity_record_id   bigint auto_increment comment '主键'
        primary key,
    customer_register_id varchar(32)                               null comment '用户ID',
    activity_id          bigint                                    null comment '活动ID',
    schedule             varchar(255) default ''                   null comment '进度记录',
    reward               varchar(255) default ''                   null comment '奖励属性',
    status               tinyint                                   null comment '参与状态',
    extend_field         varchar(255) default ''                   null comment '扩展属性',
    remark               varchar(255) default ''                   null comment '备注',
    create_time          timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time          timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间',
    last_ver             int                                       null comment '版本号',
    is_valid             tinyint                                   null comment '是否有效'
)
    comment '活动参与记录表' charset = utf8mb4;

create index idx_uid_ac_id
    on coupon_db.activity_record (customer_register_id, activity_id);

create table coupon_db.activity_reward
(
    activity_reward_id bigint auto_increment comment '主键id'
        primary key,
    stock_total        int          default 0                    null comment '总数',
    stock_remain       int          default 0                    null comment '剩余数量',
    stock_used         int          default 0                    null comment '已使用数量',
    activity_id        bigint                                    null comment '关联的活动id',
    reward_type        tinyint                                   null comment '类型',
    reward_id          bigint       default 0                    null comment '关联的奖励对应id',
    rule               varchar(500) default ''                   null comment '奖励发放规则',
    create_time        timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time        timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间',
    is_valid           tinyint      default 1                    null comment '是否有效',
    last_ver           int          default 1                    null comment '版本',
    extend_field       varchar(500) default ''                   null comment '扩展字段'
)
    comment '活动奖励库存表' charset = utf8mb4;

create index idx_activity_id
    on coupon_db.activity_reward (activity_id);

create index idx_reward_id
    on coupon_db.activity_reward (reward_id);

create table coupon_db.coupon_consume_detail
(
    coupon_consume_detail_id bigint auto_increment comment '主键ID'
        primary key,
    customer_register_id     varchar(32)  default ''                   null comment '用户id',
    coupon_customer_id       bigint       default 0                    null comment '优惠券id',
    price                    int          default 0                    null comment '优惠券金额',
    deduct_fee               int          default 0                    null comment '实际抵扣金额',
    order_id                 varchar(32)  default ''                   null comment '订单id',
    snapshot_id              varchar(32)  default ''                   null comment '支付快照Id',
    is_valid                 tinyint      default 1                    null comment '是否有效',
    last_ver                 int          default 0                    null comment '版本号',
    create_time              timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time              timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间',
    entity_id                varchar(32)  default ''                   null comment '店铺ID'
)
    comment '优惠券消费记录表' charset = utf8mb4;

create index idx_coupon_customer_id
    on coupon_db.coupon_consume_detail (coupon_customer_id);

create index idx_order_id
    on coupon_db.coupon_consume_detail (order_id);

create table coupon_db.coupon_customer
(
    coupon_customer_id   bigint auto_increment comment '优惠券id'
        primary key,
    customer_register_id varchar(32)  default ''                   null comment '用户id',
    coupon_kind_id       bigint       default 0                    null comment '优惠券模板id',
    coupon_type          tinyint      default 0                    null comment '优惠券类型',
    price                int          default 0                    null comment '优惠券金额',
    activity_id          bigint       default 0                    null comment '活动id',
    activity_type        tinyint      default 0                    null comment '活动类型',
    channel              varchar(32)  default ''                   null comment '领取渠道',
    effective_time       timestamp(3)                              null comment '生效时间',
    expire_time          timestamp(3)                              null comment '过期时间',
    status               tinyint                                   null comment '状态，1:未使用，2:已使用，3:已过期',
    extend_field         varchar(500) default ''                   null comment '扩展字段列表，json串',
    is_valid             tinyint      default 1                    null comment '是否有效',
    last_ver             int          default 1                    null comment '版本号',
    create_time          timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time          timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间'
)
    comment '用户领取记录表' charset = utf8mb4;

create index idx_customer_register_id
    on coupon_db.coupon_customer (customer_register_id);

create table coupon_db.coupon_kind
(
    coupon_kind_id bigint auto_increment comment '优惠券类型id'
        primary key,
    name           varchar(50)  default ''                   null comment '优惠名称',
    coupon_type    tinyint      default 0                    null comment '优惠券类型',
    price          int          default 0                    null comment '优惠金额',
    effect_time    bigint       default 0                    null comment '有效时长(单位:秒, 需配合规则)',
    rules          varchar(500) default ''                   null comment '规则列表，json串',
    use_range      int          default 1                    null comment '适用范围,位运算表示 1<<0:预售,1<<1 堂食 1<<2 外卖',
    extend_field   varchar(200) default ''                   null comment '扩展字段列表，json串',
    is_valid       tinyint      default 0                    null comment '是否有效',
    last_ver       int          default 1                    null comment '版本号',
    create_time    timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time    timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间'
)
    comment '优惠券模板表' charset = utf8mb4;

create table coupon_db.promotion_channel
(
    promotion_channel_id bigint auto_increment comment '主键'
        primary key,
    channel_name         varchar(50)                               null comment '渠道名称',
    channel_category     varchar(50)                               null comment '渠道分类',
    remark               varchar(255)                              null comment '备注',
    status               tinyint                                   null comment '状态（1-启用 2-停用）',
    operator             varchar(50)                               null comment '操作者',
    create_time          timestamp(3) default CURRENT_TIMESTAMP(3) null comment '创建时间',
    update_time          timestamp(3) default CURRENT_TIMESTAMP(3) null on update CURRENT_TIMESTAMP(3) comment '更新时间',
    is_valid             tinyint      default 1                    null comment '是否有效（0-失效 1-有效）'
)
    comment '推广渠道配置表' charset = utf8mb4;

