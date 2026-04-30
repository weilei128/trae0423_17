-- 农产品溯源系统数据库表结构

-- 农户表
CREATE TABLE IF NOT EXISTS `farmer` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `name` VARCHAR(50) NOT NULL COMMENT '农户姓名',
    `phone` VARCHAR(20) COMMENT '联系电话',
    `id_card` VARCHAR(20) COMMENT '身份证号',
    `address` VARCHAR(200) COMMENT '住址',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='农户表';

-- 地块表
CREATE TABLE IF NOT EXISTS `plot` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `plot_no` VARCHAR(50) NOT NULL COMMENT '地块编号',
    `name` VARCHAR(100) NOT NULL COMMENT '地块名称',
    `area` DECIMAL(10,2) COMMENT '面积(亩)',
    `location` VARCHAR(200) COMMENT '地理位置',
    `soil_type` VARCHAR(50) COMMENT '土壤类型',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-空闲 2-种植中',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_plot_no` (`plot_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='地块表';

-- 品种表
CREATE TABLE IF NOT EXISTS `variety` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `variety_no` VARCHAR(50) NOT NULL COMMENT '品种编号',
    `name` VARCHAR(100) NOT NULL COMMENT '品种名称',
    `category` VARCHAR(50) COMMENT '分类（蔬菜、水果、粮食等）',
    `growth_cycle` INT COMMENT '生长周期(天)',
    `description` VARCHAR(500) COMMENT '品种描述',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-启用 0-禁用',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_variety_no` (`variety_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='品种表';

-- 种植档案表
CREATE TABLE IF NOT EXISTS `planting_archive` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `archive_no` VARCHAR(50) NOT NULL COMMENT '档案编号',
    `plot_id` BIGINT NOT NULL COMMENT '地块ID',
    `variety_id` BIGINT NOT NULL COMMENT '品种ID',
    `farmer_id` BIGINT NOT NULL COMMENT '农户ID',
    `planting_date` DATE COMMENT '种植日期',
    `expected_harvest_date` DATE COMMENT '预计收获日期',
    `actual_harvest_date` DATE COMMENT '实际收获日期',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-种植中 2-已收获 3-已完成',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_archive_no` (`archive_no`),
    KEY `idx_plot_id` (`plot_id`),
    KEY `idx_variety_id` (`variety_id`),
    KEY `idx_farmer_id` (`farmer_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='种植档案表';

-- 生产记录表（施肥/用药/灌溉）
CREATE TABLE IF NOT EXISTS `production_record` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `record_no` VARCHAR(50) NOT NULL COMMENT '记录编号',
    `archive_id` BIGINT NOT NULL COMMENT '种植档案ID',
    `type` TINYINT NOT NULL COMMENT '类型：1-施肥 2-用药 3-灌溉',
    `operation_date` DATE COMMENT '操作日期',
    `product_name` VARCHAR(100) COMMENT '产品名称（肥料/农药名称）',
    `dosage` VARCHAR(50) COMMENT '用量',
    `method` VARCHAR(200) COMMENT '使用方法',
    `operator` VARCHAR(50) COMMENT '操作人',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_record_no` (`record_no`),
    KEY `idx_archive_id` (`archive_id`),
    KEY `idx_type` (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='生产记录表';

-- 检测记录表
CREATE TABLE IF NOT EXISTS `detection_record` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `detection_no` VARCHAR(50) NOT NULL COMMENT '检测编号',
    `archive_id` BIGINT NOT NULL COMMENT '种植档案ID',
    `batch_no` VARCHAR(50) COMMENT '批次号',
    `detection_date` DATE COMMENT '检测日期',
    `detection_org` VARCHAR(100) COMMENT '检测机构',
    `detection_items` VARCHAR(500) COMMENT '检测项目',
    `result` TINYINT DEFAULT 0 COMMENT '检测结果：1-合格 0-不合格',
    `report_url` VARCHAR(500) COMMENT '检测报告URL',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_detection_no` (`detection_no`),
    KEY `idx_archive_id` (`archive_id`),
    KEY `idx_batch_no` (`batch_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='检测记录表';

-- 溯源码表
CREATE TABLE IF NOT EXISTS `traceability_code` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `code` VARCHAR(100) NOT NULL COMMENT '溯源码',
    `batch_no` VARCHAR(50) NOT NULL COMMENT '批次号',
    `archive_id` BIGINT NOT NULL COMMENT '种植档案ID',
    `detection_id` BIGINT COMMENT '检测记录ID',
    `product_name` VARCHAR(100) COMMENT '产品名称',
    `quantity` INT DEFAULT 0 COMMENT '数量',
    `unit` VARCHAR(20) COMMENT '单位',
    `qr_code_url` VARCHAR(500) COMMENT '二维码图片URL',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-可用 0-已使用',
    `generate_time` DATETIME COMMENT '生成时间',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_code` (`code`),
    KEY `idx_batch_no` (`batch_no`),
    KEY `idx_archive_id` (`archive_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='溯源码表';

-- 仓库表
CREATE TABLE IF NOT EXISTS `warehouse` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `warehouse_no` VARCHAR(50) NOT NULL COMMENT '仓库编号',
    `name` VARCHAR(100) NOT NULL COMMENT '仓库名称',
    `location` VARCHAR(200) COMMENT '仓库位置',
    `capacity` DECIMAL(10,2) COMMENT '容量',
    `manager` VARCHAR(50) COMMENT '负责人',
    `phone` VARCHAR(20) COMMENT '联系电话',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-启用 0-禁用',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_warehouse_no` (`warehouse_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='仓库表';

-- 库存表
CREATE TABLE IF NOT EXISTS `inventory` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `warehouse_id` BIGINT NOT NULL COMMENT '仓库ID',
    `batch_no` VARCHAR(50) NOT NULL COMMENT '批次号',
    `product_name` VARCHAR(100) COMMENT '产品名称',
    `quantity` INT DEFAULT 0 COMMENT '库存数量',
    `unit` VARCHAR(20) COMMENT '单位',
    `in_date` DATE COMMENT '入库日期',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-在库 2-出库',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_warehouse_id` (`warehouse_id`),
    KEY `idx_batch_no` (`batch_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='库存表';

-- 入库记录表
CREATE TABLE IF NOT EXISTS `warehouse_in` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `in_no` VARCHAR(50) NOT NULL COMMENT '入库单号',
    `warehouse_id` BIGINT NOT NULL COMMENT '仓库ID',
    `batch_no` VARCHAR(50) NOT NULL COMMENT '批次号',
    `archive_id` BIGINT COMMENT '种植档案ID',
    `detection_id` BIGINT COMMENT '检测记录ID',
    `product_name` VARCHAR(100) COMMENT '产品名称',
    `quantity` INT COMMENT '入库数量',
    `unit` VARCHAR(20) COMMENT '单位',
    `in_date` DATE COMMENT '入库日期',
    `operator` VARCHAR(50) COMMENT '操作人',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_in_no` (`in_no`),
    KEY `idx_warehouse_id` (`warehouse_id`),
    KEY `idx_batch_no` (`batch_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='入库记录表';

-- 出库记录表
CREATE TABLE IF NOT EXISTS `warehouse_out` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `out_no` VARCHAR(50) NOT NULL COMMENT '出库单号',
    `warehouse_id` BIGINT NOT NULL COMMENT '仓库ID',
    `batch_no` VARCHAR(50) NOT NULL COMMENT '批次号',
    `product_name` VARCHAR(100) COMMENT '产品名称',
    `quantity` INT COMMENT '出库数量',
    `unit` VARCHAR(20) COMMENT '单位',
    `out_date` DATE COMMENT '出库日期',
    `operator` VARCHAR(50) COMMENT '操作人',
    `destination` VARCHAR(200) COMMENT '目的地',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_out_no` (`out_no`),
    KEY `idx_warehouse_id` (`warehouse_id`),
    KEY `idx_batch_no` (`batch_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='出库记录表';

-- 订单表
CREATE TABLE IF NOT EXISTS `orders` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_no` VARCHAR(50) NOT NULL COMMENT '订单号',
    `customer_name` VARCHAR(50) COMMENT '客户姓名',
    `customer_phone` VARCHAR(20) COMMENT '客户电话',
    `customer_address` VARCHAR(200) COMMENT '配送地址',
    `total_amount` DECIMAL(10,2) COMMENT '订单总金额',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-待配送 2-配送中 3-已完成 4-已取消',
    `order_time` DATETIME COMMENT '下单时间',
    `remark` VARCHAR(500) COMMENT '备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_order_no` (`order_no`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 订单明细表
CREATE TABLE IF NOT EXISTS `order_item` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `batch_no` VARCHAR(50) NOT NULL COMMENT '批次号',
    `product_name` VARCHAR(100) COMMENT '产品名称',
    `quantity` INT COMMENT '数量',
    `unit` VARCHAR(20) COMMENT '单位',
    `unit_price` DECIMAL(10,2) COMMENT '单价',
    `amount` DECIMAL(10,2) COMMENT '金额',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

-- 配送单表
CREATE TABLE IF NOT EXISTS `delivery_order` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `delivery_no` VARCHAR(50) NOT NULL COMMENT '配送单号',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `batch_no` VARCHAR(50) COMMENT '批次号',
    `product_name` VARCHAR(100) COMMENT '产品名称',
    `quantity` INT COMMENT '配送数量',
    `unit` VARCHAR(20) COMMENT '单位',
    `receiver_name` VARCHAR(50) COMMENT '收货人姓名',
    `receiver_phone` VARCHAR(20) COMMENT '收货人电话',
    `delivery_address` VARCHAR(200) COMMENT '配送地址',
    `delivery_person` VARCHAR(50) COMMENT '配送员',
    `delivery_time` DATETIME COMMENT '配送时间',
    `status` TINYINT DEFAULT 1 COMMENT '状态：1-待配送 2-配送中 3-已签收',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_delivery_no` (`delivery_no`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='配送单表';

-- 签收记录表
CREATE TABLE IF NOT EXISTS `sign_record` (
    `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `sign_no` VARCHAR(50) NOT NULL COMMENT '签收单号',
    `delivery_id` BIGINT NOT NULL COMMENT '配送单ID',
    `order_id` BIGINT NOT NULL COMMENT '订单ID',
    `sign_time` DATETIME COMMENT '签收时间',
    `sign_person` VARCHAR(50) COMMENT '签收人',
    `sign_remark` VARCHAR(500) COMMENT '签收备注',
    `create_time` DATETIME COMMENT '创建时间',
    `update_time` DATETIME COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_sign_no` (`sign_no`),
    KEY `idx_delivery_id` (`delivery_id`),
    KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='签收记录表';
