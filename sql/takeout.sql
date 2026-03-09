-- ----------------------------
-- 1、商家管理表
-- ----------------------------
drop table if exists takeout_merchant;
create table takeout_merchant (
  merchant_id       bigint(20)      not null auto_increment    comment '商家ID',
  merchant_name     varchar(100)    not null                   comment '商家名称',
  logo              varchar(255)    default ''                 comment '商家Logo',
  address           varchar(255)    default ''                 comment '地址',
  phone             varchar(20)     default ''                 comment '联系电话',
  status            char(1)         default '0'                comment '商家状态（0营业 1休息 2待审核）',
  rating            decimal(3,1)    default 5.0                comment '评分',
  delivery_fee      decimal(10,2)   default 0.00               comment '配送费',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (merchant_id)
) engine=innodb comment = '商家管理表';

-- ----------------------------
-- 2、菜品分类表
-- ----------------------------
drop table if exists takeout_category;
create table takeout_category (
  category_id       bigint(20)      not null auto_increment    comment '分类ID',
  merchant_id       bigint(20)      not null                   comment '商家ID',
  category_name     varchar(50)     not null                   comment '分类名称',
  sort              int(4)          default 0                  comment '显示顺序',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  primary key (category_id)
) engine=innodb comment = '菜品分类表';

-- ----------------------------
-- 3、菜品信息表
-- ----------------------------
drop table if exists takeout_dish;
create table takeout_dish (
  dish_id           bigint(20)      not null auto_increment    comment '菜品ID',
  category_id       bigint(20)      not null                   comment '分类ID',
  merchant_id       bigint(20)      not null                   comment '商家ID',
  dish_name         varchar(100)    not null                   comment '菜品名称',
  price             decimal(10,2)   not null                   comment '单价',
  image             varchar(255)    default ''                 comment '菜品图片',
  inventory         int(11)         default 0                  comment '库存',
  sales_volume      int(11)         default 0                  comment '销量',
  status            char(1)         default '0'                comment '菜品状态（0上架 1下架）',
  create_by         varchar(64)     default ''                 comment '创建者',
  create_time       datetime                                   comment '创建时间',
  update_by         varchar(64)     default ''                 comment '更新者',
  update_time       datetime                                   comment '更新时间',
  remark            varchar(500)    default null               comment '备注',
  primary key (dish_id)
) engine=innodb comment = '菜品信息表';

-- ----------------------------
-- 4、订单表
-- ----------------------------
drop table if exists takeout_order;
create table takeout_order (
  order_id          bigint(20)      not null auto_increment    comment '订单ID',
  order_sn          varchar(64)     not null                   comment '订单号',
  user_id           bigint(20)      not null                   comment '用户ID',
  merchant_id       bigint(20)      not null                   comment '商家ID',
  total_amount      decimal(10,2)   not null                   comment '订单总额',
  pay_amount        decimal(10,2)   not null                   comment '应付金额',
  status            char(1)         default '0'                comment '订单状态（0待支付 1已支付 2制作中 3配送中 4已送达 5已取消）',
  pay_time          datetime                                   comment '支付时间',
  delivery_address  varchar(255)    default ''                 comment '送货地址',
  create_time       datetime                                   comment '创建时间',
  update_time       datetime                                   comment '更新时间',
  primary key (order_id),
  unique key (order_sn)
) engine=innodb comment = '订单表';

-- ----------------------------
-- 5、订单明细表
-- ----------------------------
drop table if exists takeout_order_item;
create table takeout_order_item (
  item_id           bigint(20)      not null auto_increment    comment '明细ID',
  order_id          bigint(20)      not null                   comment '订单ID',
  dish_id           bigint(20)      not null                   comment '菜品ID',
  dish_name         varchar(100)                               comment '菜品名称',
  price             decimal(10,2)                              comment '单价',
  quantity          int(11)                                    comment '数量',
  primary key (item_id)
) engine=innodb comment = '订单明细表';

-- ----------------------------
-- 6、会员信息表
-- ----------------------------
drop table if exists takeout_member;
create table takeout_member (
  member_id         bigint(20)      not null auto_increment    comment '会员ID',
  openid            varchar(128)    not null                   comment '微信OpenID',
  nickname          varchar(50)                                comment '昵称',
  avatar            varchar(255)                               comment '头像',
  phone             varchar(20)                                comment '手机号',
  points            int(11)         default 0                  comment '积分',
  balance           decimal(10,2)   default 0.00               comment '余额',
  create_time       datetime                                   comment '创建时间',
  update_time       datetime                                   comment '更新时间',
  primary key (member_id),
  unique key (openid)
) engine=innodb comment = '会员信息表';

-- ----------------------------
-- 7、优惠券表
-- ----------------------------
drop table if exists takeout_coupon;
create table takeout_coupon (
  coupon_id         bigint(20)      not null auto_increment    comment '优惠券ID',
  coupon_name       varchar(100)    not null                   comment '优惠券名称',
  type              char(1)         default '0'                comment '优惠券类型（0满减 1折扣）',
  min_amount        decimal(10,2)   default 0.00               comment '最小消费金额',
  discount_amount   decimal(10,2)   default 0.00               comment '折扣金额',
  discount_rate     decimal(3,2)    default 1.00               comment '折扣率',
  start_time        datetime                                   comment '开始时间',
  end_time          datetime                                   comment '结束时间',
  status            char(1)         default '0'                comment '状态（0正常 1已过期）',
  create_time       datetime                                   comment '创建时间',
  primary key (coupon_id)
) engine=innodb comment = '优惠券表';

-- ----------------------------
-- 8、秒杀活动表
-- ----------------------------
drop table if exists takeout_seckill;
create table takeout_seckill (
  seckill_id        bigint(20)      not null auto_increment    comment '秒杀ID',
  dish_id           bigint(20)      not null                   comment '菜品ID',
  seckill_price     decimal(10,2)   not null                   comment '秒杀价格',
  stock_count       int(11)         not null                   comment '秒杀库存',
  start_time        datetime                                   comment '开始时间',
  end_time          datetime                                   comment '结束时间',
  status            char(1)         default '0'                comment '状态（0开启 1关闭）',
  primary key (seckill_id)
) engine=innodb comment = '秒杀活动表';

-- ----------------------------
-- 修改用户信息表，增加商家ID
-- ----------------------------
alter table sys_user add merchant_id bigint(20) default null comment '商家ID';
