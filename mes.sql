/*
 Navicat Premium Dump SQL

 Source Server         : 百战智慧农业
 Source Server Type    : MySQL
 Source Server Version : 80043 (8.0.43)
 Source Host           : localhost:3306
 Source Schema         : mes

 Target Server Type    : MySQL
 Target Server Version : 80043 (8.0.43)
 File Encoding         : 65001

 Date: 11/01/2026 15:51:04
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for eq_equipment
-- ----------------------------
DROP TABLE IF EXISTS `eq_equipment`;
CREATE TABLE `eq_equipment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `equipment_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `equipment_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `model` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `manufacturer` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `purchase_date` date NULL DEFAULT NULL COMMENT '????',
  `install_date` date NULL DEFAULT NULL COMMENT '????',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'NORMAL' COMMENT '???NORMAL-???MAINTENANCE-????FAULT-???SCRAP-??',
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `responsible_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_equipment_code`(`equipment_code` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '???' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of eq_equipment
-- ----------------------------

-- ----------------------------
-- Table structure for eq_maintenance
-- ----------------------------
DROP TABLE IF EXISTS `eq_maintenance`;
CREATE TABLE `eq_maintenance`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `equipment_id` bigint NOT NULL COMMENT '??ID',
  `maintenance_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '?????DAILY-?????PREVENTIVE-??????CORRECTIVE-????',
  `maintenance_date` datetime NULL DEFAULT NULL COMMENT '????',
  `maintenance_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `maintenance_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'SUCCESS' COMMENT '?????SUCCESS-???FAILED-??',
  `cost` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `next_maintenance_date` datetime NULL DEFAULT NULL COMMENT '??????',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_equipment_id`(`equipment_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '???????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of eq_maintenance
-- ----------------------------

-- ----------------------------
-- Table structure for mat_inventory
-- ----------------------------
DROP TABLE IF EXISTS `mat_inventory`;
CREATE TABLE `mat_inventory`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `material_id` bigint NOT NULL COMMENT '??ID',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `locked_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `available_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_material_warehouse`(`material_id` ASC, `warehouse_id` ASC) USING BTREE,
  INDEX `idx_material_id`(`material_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mat_inventory
-- ----------------------------

-- ----------------------------
-- Table structure for mat_material
-- ----------------------------
DROP TABLE IF EXISTS `mat_material`;
CREATE TABLE `mat_material`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `material_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '?????RAW-????SEMI-????FINISHED-??',
  `specification` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `safety_stock` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `max_stock` decimal(10, 2) NULL DEFAULT NULL COMMENT '????',
  `min_stock` decimal(10, 2) NULL DEFAULT NULL COMMENT '????',
  `status` tinyint NULL DEFAULT 1 COMMENT '???1-???0-??',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_material_code`(`material_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '???' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mat_material
-- ----------------------------

-- ----------------------------
-- Table structure for mat_stock_record
-- ----------------------------
DROP TABLE IF EXISTS `mat_stock_record`;
CREATE TABLE `mat_stock_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `record_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `material_id` bigint NOT NULL COMMENT '??ID',
  `warehouse_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `record_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '?????IN-???OUT-??',
  `quantity` decimal(10, 2) NOT NULL COMMENT '??',
  `unit_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '??',
  `total_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '??',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_record_no`(`record_no` ASC) USING BTREE,
  INDEX `idx_material_id`(`material_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '????????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mat_stock_record
-- ----------------------------

-- ----------------------------
-- Table structure for mes_equipment
-- ----------------------------
DROP TABLE IF EXISTS `mes_equipment`;
CREATE TABLE `mes_equipment`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `equipment_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备编码',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '设备名称',
  `equipment_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备类型',
  `model` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格型号',
  `manufacturer` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '生产厂家',
  `manufacture_date` date NULL DEFAULT NULL COMMENT '出厂日期',
  `purchase_date` date NULL DEFAULT NULL COMMENT '采购日期',
  `installation_date` date NULL DEFAULT NULL COMMENT '安装日期',
  `serial_number` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '序列号',
  `location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '安装位置',
  `department_id` bigint NULL DEFAULT NULL COMMENT '所属部门ID',
  `department_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '所属部门',
  `responsible_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '负责人',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '正常' COMMENT '设备状态：正常/维修中/停用/报废',
  `maintenance_cycle` int NULL DEFAULT NULL COMMENT '维护周期（天）',
  `last_maintenance_date` date NULL DEFAULT NULL COMMENT '上次维护日期',
  `next_maintenance_date` date NULL DEFAULT NULL COMMENT '下次维护日期',
  `rated_power` decimal(10, 2) NULL DEFAULT NULL COMMENT '额定功率（KW）',
  `rated_voltage` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '额定电压（V）',
  `rated_current` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '额定电流（A）',
  `equipment_value` decimal(12, 2) NULL DEFAULT NULL COMMENT '设备价值（元）',
  `depreciation_years` int NULL DEFAULT NULL COMMENT '折旧年限',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_equipment_code`(`equipment_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '设备档案表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_equipment
-- ----------------------------
INSERT INTO `mes_equipment` VALUES (1, 'EQ001', '数控车床CNC-01', '生产设备', 'CK6150', '大连机床集团', '2024-01-15', '2024-02-01', '2024-02-10', 'SN20240115001', '一车间', 1, '生产部', '张三', '正常', 30, '2024-12-15', '2025-01-15', 15.50, '380V', '32A', 850000.00, 10, '高精度数控车床，用于精密零件加工', '2026-01-10 22:06:39', '2026-01-10 22:06:39', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (2, 'EQ002', '加工中心VMC-01', '生产设备', 'VMC850', '北京精雕科技', '2024-03-20', '2024-04-01', '2024-04-15', 'SN20240320001', '一车间', 1, '生产部', '李四', '正常', 30, '2024-12-20', '2025-01-20', 22.00, '380V', '45A', 1200000.00, 10, '立式加工中心，三轴联动', '2026-01-10 22:08:04', '2026-01-10 22:08:04', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (3, 'EQ003', '注塑机ZJ-01', '生产设备', 'ZJ-200', '海天塑机', '2024-02-10', '2024-02-20', '2024-03-01', 'SN20240210001', '二车间', 1, '生产部', '王五', '正常', 30, '2024-12-10', '2025-01-10', 55.00, '380V', '110A', 680000.00, 10, '精密注塑机，用于塑料件生产', '2026-01-10 22:08:04', '2026-01-10 22:08:04', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (4, 'EQ004', '激光切割机LG-01', '生产设备', 'LG-3015', '大族激光', '2024-04-05', '2024-04-15', '2024-04-25', 'SN20240405001', '一车间', 1, '生产部', '赵六', '正常', 30, '2024-12-05', '2025-01-05', 8.50, '380V', '20A', 950000.00, 10, '光纤激光切割机，高精度切割', '2026-01-10 22:08:04', '2026-01-10 22:08:04', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (5, 'EQ005', '压力机YL-01', '生产设备', 'YL-200T', '济南二机床', '2024-01-25', '2024-02-05', '2024-02-15', 'SN20240125001', '二车间', 1, '生产部', '孙七', '正常', 30, '2024-12-25', '2025-01-25', 30.00, '380V', '60A', 750000.00, 10, '200吨液压压力机', '2026-01-10 22:08:04', '2026-01-10 22:08:04', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (6, 'EQ006', '三坐标测量机CMM-01', '检测设备', 'CMM-500', '海克斯康', '2024-03-15', '2024-03-25', '2024-04-01', 'SN20240315001', '质检部', 2, '质检部', '周八', '正常', 30, '2024-12-15', '2025-01-15', 3.50, '220V', '15A', 1500000.00, 10, '高精度三坐标测量机', '2026-01-10 22:08:51', '2026-01-10 22:08:51', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (7, 'EQ007', '硬度计HD-01', '检测设备', 'HD-200', '时代之峰', '2024-02-28', '2024-03-05', '2024-03-10', 'SN20240228001', '质检部', 2, '质检部', '吴九', '正常', 30, '2024-12-28', '2025-01-28', 0.50, '220V', '5A', 85000.00, 10, '便携式硬度计', '2026-01-10 22:08:51', '2026-01-10 22:08:51', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (8, 'EQ008', '叉车FC-01', '运输设备', 'FC-3T', '合力叉车', '2024-01-10', '2024-01-15', '2024-01-20', 'SN20240110001', '仓库', 3, '仓储部', '郑十', '正常', 30, '2024-12-10', '2025-01-10', 45.00, '380V', '80A', 280000.00, 10, '3吨内燃平衡重式叉车', '2026-01-10 22:08:51', '2026-01-10 22:08:51', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (9, 'EQ009', '空压机KY-01', '辅助设备', 'KY-20', '阿特拉斯', '2024-02-05', '2024-02-10', '2024-02-15', 'SN20240205001', '动力房', 1, '生产部', '冯十一', '正常', 30, '2024-12-05', '2025-01-05', 132.00, '380V', '250A', 450000.00, 10, '20立方螺杆空压机', '2026-01-10 22:08:51', '2026-01-10 22:08:51', 'admin', NULL);
INSERT INTO `mes_equipment` VALUES (10, 'EQ010', '行车XH-01', '运输设备', 'XH-10T', '河南矿山', '2024-03-01', '2024-03-10', '2024-03-20', 'SN20240301001', '一车间', 1, '生产部', '陈十二', '正常', 30, '2024-12-01', '2025-01-01', 37.00, '380V', '70A', 380000.00, 10, '10吨单梁起重机', '2026-01-10 22:08:51', '2026-01-10 22:08:51', 'admin', NULL);

-- ----------------------------
-- Table structure for mes_equipment_fault
-- ----------------------------
DROP TABLE IF EXISTS `mes_equipment_fault`;
CREATE TABLE `mes_equipment_fault`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `fault_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '故障单号',
  `equipment_id` bigint NOT NULL COMMENT '设备ID',
  `equipment_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备编码',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备名称',
  `fault_time` datetime NULL DEFAULT NULL COMMENT '故障时间',
  `fault_date` datetime NOT NULL COMMENT '故障发生时间',
  `fault_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '故障类型',
  `report_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '报修人',
  `report_time` datetime NULL DEFAULT NULL COMMENT '报修时间',
  `fault_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '故障描述',
  `fault_level` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '故障等级：一般/严重/紧急',
  `repair_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '维修人员',
  `repair_start_time` datetime NULL DEFAULT NULL COMMENT '维修开始时间',
  `repair_end_time` datetime NULL DEFAULT NULL COMMENT '维修结束时间',
  `repair_date` datetime NULL DEFAULT NULL COMMENT '维修时间',
  `repair_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '维修内容',
  `repair_result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '已修复' COMMENT '维修结果：已修复/未修复/报废',
  `downtime` int NULL DEFAULT NULL COMMENT '停机时间（小时）',
  `repair_cost` decimal(10, 2) NULL DEFAULT NULL COMMENT '维修费用',
  `parts_used` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '使用零件',
  `fault_cause` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '故障原因',
  `preventive_measures` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '预防措施',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_fault_no`(`fault_no` ASC) USING BTREE,
  INDEX `idx_equipment_id`(`equipment_id` ASC) USING BTREE,
  INDEX `idx_equipment_code`(`equipment_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '设备故障表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_equipment_fault
-- ----------------------------
INSERT INTO `mes_equipment_fault` VALUES (1, 'GZ20250105001', 1, 'EQ001', '数控车床CNC-01', NULL, '2025-01-05 10:30:00', '电气故障', '张三', NULL, '主轴电机过热报警，无法启动', '严重', '张三', NULL, NULL, '2025-01-05 14:00:00', '更换主轴电机轴承，检查冷却系统', '已修复', 4, NULL, NULL, NULL, NULL, '故障已排除，设备运行正常', '2026-01-10 22:10:11', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_fault` VALUES (2, 'GZ20250108001', 3, 'EQ003', '注塑机ZJ-01', NULL, '2025-01-08 09:15:00', '液压故障', '李四', NULL, '液压系统压力不足，无法正常工作', '一般', '王五', NULL, NULL, '2025-01-08 11:30:00', '更换液压泵密封件，清洗液压油路', '已修复', 2, NULL, NULL, NULL, NULL, '液压系统恢复正常', '2026-01-10 22:10:11', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_fault` VALUES (3, 'GZ20250109001', 4, 'EQ004', '激光切割机LG-01', NULL, '2025-01-09 14:20:00', '光学故障', '王五', NULL, '激光功率不稳定，切割质量下降', '严重', '赵六', NULL, NULL, '2025-01-09 17:00:00', '更换激光器模块，校准光路', '已修复', 3, NULL, NULL, NULL, NULL, '激光功率恢复正常', '2026-01-10 22:10:11', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_fault` VALUES (4, 'GZ20250110001', 5, 'EQ005', '压力机YL-01', NULL, '2025-01-10 08:00:00', '机械故障', '赵六', NULL, '滑块导轨磨损严重，运行异响', '紧急', '孙七', NULL, NULL, '2025-01-10 12:00:00', '更换导轨，调整滑块间隙', '已修复', 4, NULL, NULL, NULL, NULL, '设备运行平稳', '2026-01-10 22:10:11', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_fault` VALUES (5, 'GZ20250110002', 9, 'EQ009', '空压机KY-01', NULL, '2025-01-10 16:45:00', '电气故障', '孙七', NULL, '电机启动困难，电流过大', '一般', '冯十一', NULL, NULL, '2025-01-10 18:00:00', '更换电机启动电容，检查接线', '已修复', 1, NULL, NULL, NULL, NULL, '电机启动正常', '2026-01-10 22:10:11', '2026-01-10 23:39:16', 'admin', NULL);

-- ----------------------------
-- Table structure for mes_equipment_inspection
-- ----------------------------
DROP TABLE IF EXISTS `mes_equipment_inspection`;
CREATE TABLE `mes_equipment_inspection`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `inspection_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '点检单号',
  `equipment_id` bigint NOT NULL COMMENT '设备ID',
  `equipment_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备编码',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备名称',
  `inspection_date` date NOT NULL COMMENT '点检日期',
  `inspection_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '点检类型：日常点检/定期点检',
  `inspection_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '点检人员',
  `inspection_items` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '点检项目',
  `inspection_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '点检内容',
  `inspection_result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '正常' COMMENT '点检结果：正常/异常',
  `abnormal_items` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '异常项目',
  `handling_measures` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处理措施',
  `next_inspection_date` date NULL DEFAULT NULL COMMENT '下次点检日期',
  `abnormal_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '异常描述',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_inspection_no`(`inspection_no` ASC) USING BTREE,
  INDEX `idx_equipment_id`(`equipment_id` ASC) USING BTREE,
  INDEX `idx_equipment_code`(`equipment_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '设备点检表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_equipment_inspection
-- ----------------------------
INSERT INTO `mes_equipment_inspection` VALUES (1, 'DJ20250101001', 1, 'EQ001', '数控车床CNC-01', '2025-01-01', '日常点检', '张三', NULL, '检查设备外观，检查润滑系统，检查冷却系统，检查电气系统', '合格', '无异常', NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:25', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (2, 'DJ20250102001', 2, 'EQ002', '加工中心VMC-01', '2025-01-02', '日常点检', '李四', NULL, '检查设备外观，检查主轴系统，检查导轨润滑，检查气压系统', '合格', '无异常', NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:25', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (3, 'DJ20250103001', 3, 'EQ003', '注塑机ZJ-01', '2025-01-03', '日常点检', '王五', NULL, '检查设备外观，检查液压系统，检查温控系统，检查安全装置', '合格', '主轴温度偏高，建议检查冷却系统', NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:25', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (4, 'DJ20250104001', 4, 'EQ004', '激光切割机LG-01', '2025-01-04', '日常点检', '赵六', NULL, '检查设备外观，检查激光器，检查冷却系统，检查防护装置', '合格', '无异常', NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:25', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (5, 'DJ20250105001', 5, 'EQ005', '压力机YL-01', '2025-01-05', '日常点检', '孙七', NULL, '检查设备外观，检查液压系统，检查滑块导轨，检查安全装置', '合格', '液压系统压力波动，需要检查油泵', NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:25', '2026-01-10 23:39:16', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (6, 'DJ20250106001', 6, 'EQ006', '三坐标测量机CMM-01', '2025-01-06', '日常点检', '周八', NULL, '检查设备外观，检查气浮轴承，检查测量系统，检查气源系统', '合格', NULL, NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:53', '2026-01-10 22:11:53', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (7, 'DJ20250107001', 7, 'EQ007', '硬度计HD-01', '2025-01-07', '日常点检', '吴九', NULL, '检查设备外观，检查压头，检查电源，检查校准状态', '合格', NULL, NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:53', '2026-01-10 22:11:53', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (8, 'DJ20250108001', 8, 'EQ008', '叉车FC-01', '2025-01-08', '日常点检', '郑十', NULL, '检查车辆外观，检查液压系统，检查制动系统，检查轮胎', '合格', NULL, NULL, NULL, NULL, '车辆运行正常，无异常', '2026-01-10 22:11:53', '2026-01-10 22:11:53', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (9, 'DJ20250109001', 9, 'EQ009', '空压机KY-01', '2025-01-09', '日常点检', '冯十一', NULL, '检查设备外观，检查润滑油位，检查冷却系统，检查安全阀', '合格', NULL, NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:53', '2026-01-10 22:11:53', 'admin', NULL);
INSERT INTO `mes_equipment_inspection` VALUES (10, 'DJ20250110001', 10, 'EQ010', '行车XH-01', '2025-01-10', '日常点检', '陈十二', NULL, '检查设备外观，检查钢丝绳，检查制动器，检查限位器', '合格', NULL, NULL, NULL, NULL, '设备运行正常，无异常', '2026-01-10 22:11:53', '2026-01-10 22:11:53', 'admin', NULL);

-- ----------------------------
-- Table structure for mes_equipment_maintenance
-- ----------------------------
DROP TABLE IF EXISTS `mes_equipment_maintenance`;
CREATE TABLE `mes_equipment_maintenance`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `maintenance_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '维护单号',
  `equipment_id` bigint NOT NULL COMMENT '设备ID',
  `equipment_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备编码',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备名称',
  `maintenance_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '维护类型：日常保养/定期保养/故障维修',
  `maintenance_date` date NOT NULL COMMENT '维护日期',
  `maintenance_content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '维护内容',
  `maintenance_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '维护人员',
  `maintenance_result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '完成' COMMENT '维护结果：完成/部分完成/未完成',
  `cost` decimal(10, 2) NULL DEFAULT NULL COMMENT '维护费用',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  `parts_used` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `next_maintenance_date` date NULL DEFAULT NULL COMMENT '??????',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_maintenance_no`(`maintenance_no` ASC) USING BTREE,
  INDEX `idx_equipment_id`(`equipment_id` ASC) USING BTREE,
  INDEX `idx_equipment_code`(`equipment_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '设备维护保养表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_equipment_maintenance
-- ----------------------------
INSERT INTO `mes_equipment_maintenance` VALUES (1, 'WH20250101001', 1, 'EQ001', '数控车床CNC-01', '日常保养', '2025-01-01', '检查润滑系统，更换润滑油，清洁设备表面', '张三', '完成', 500.00, '设备运行正常，无异常', '2026-01-10 22:09:08', '2026-01-10 22:09:08', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (2, 'WH20250102001', 2, 'EQ002', '加工中心VMC-01', '定期保养', '2025-01-02', '检查主轴精度，更换冷却液，清洁导轨', '李四', '完成', 1200.00, '主轴精度符合要求', '2026-01-10 22:09:08', '2026-01-10 22:09:08', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (3, 'WH20250103001', 3, 'EQ003', '注塑机ZJ-01', '日常保养', '2025-01-03', '检查液压系统，更换滤芯，清洁模具', '王五', '完成', 800.00, '液压系统压力正常', '2026-01-10 22:09:08', '2026-01-10 22:09:08', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (4, 'WH20250104001', 4, 'EQ004', '激光切割机LG-01', '定期保养', '2025-01-04', '检查激光器，校准光路，更换保护镜片', '赵六', '完成', 2500.00, '激光器功率稳定', '2026-01-10 22:09:08', '2026-01-10 22:09:08', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (5, 'WH20250105001', 5, 'EQ005', '压力机YL-01', '日常保养', '2025-01-05', '检查液压系统，更换密封件，润滑导轨', '孙七', '完成', 600.00, '设备运行平稳', '2026-01-10 22:09:08', '2026-01-10 22:09:08', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (6, 'WH20250106001', 6, 'EQ006', '三坐标测量机CMM-01', '定期保养', '2025-01-06', '校准测量系统，更换气浮轴承，清洁测量平台', '周八', '完成', 3000.00, '测量精度符合要求', '2026-01-10 22:09:38', '2026-01-10 22:09:38', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (7, 'WH20250107001', 7, 'EQ007', '硬度计HD-01', '日常保养', '2025-01-07', '校准硬度计，更换压头，清洁仪器', '吴九', '完成', 200.00, '仪器精度正常', '2026-01-10 22:09:38', '2026-01-10 22:09:38', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (8, 'WH20250108001', 8, 'EQ008', '叉车FC-01', '定期保养', '2025-01-08', '更换机油，检查液压系统，润滑传动部件', '郑十', '完成', 1500.00, '叉车运行正常', '2026-01-10 22:09:38', '2026-01-10 22:09:38', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (9, 'WH20250109001', 9, 'EQ009', '空压机KY-01', '定期保养', '2025-01-09', '更换空气滤芯，检查润滑油，清洁散热器', '冯十一', '完成', 2000.00, '空压机运行平稳', '2026-01-10 22:09:38', '2026-01-10 22:09:38', 'admin', NULL, NULL, NULL);
INSERT INTO `mes_equipment_maintenance` VALUES (10, 'WH20250110001', 10, 'EQ010', '行车XH-01', '日常保养', '2025-01-10', '检查钢丝绳，润滑滑轮，检查制动器', '陈十二', '完成', 400.00, '行车运行安全', '2026-01-10 22:09:38', '2026-01-10 22:09:38', 'admin', NULL, NULL, NULL);

-- ----------------------------
-- Table structure for mes_equipment_run_record
-- ----------------------------
DROP TABLE IF EXISTS `mes_equipment_run_record`;
CREATE TABLE `mes_equipment_run_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `equipment_id` bigint NOT NULL COMMENT '设备ID',
  `equipment_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备编码',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备名称',
  `run_date` date NOT NULL COMMENT '运行日期',
  `start_time` time NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` time NULL DEFAULT NULL COMMENT '结束时间',
  `run_duration` int NULL DEFAULT NULL COMMENT '运行时长（分钟）',
  `run_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '正常' COMMENT '运行状态：正常/异常',
  `production_quantity` int NULL DEFAULT NULL COMMENT '生产数量',
  `energy_consumption` decimal(10, 2) NULL DEFAULT NULL COMMENT '能耗（度）',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作员',
  `abnormal_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '异常描述',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_equipment_id`(`equipment_id` ASC) USING BTREE,
  INDEX `idx_run_date`(`run_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '设备运行记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_equipment_run_record
-- ----------------------------
INSERT INTO `mes_equipment_run_record` VALUES (1, 1, 'EQ001', '数控车床CNC-01', '2025-01-01', '08:00:00', '17:00:00', 540, '正常', 120, 150.50, '张三', NULL, '设备运行正常，完成生产任务', '2026-01-10 22:12:39', '2026-01-10 22:12:39');
INSERT INTO `mes_equipment_run_record` VALUES (2, 2, 'EQ002', '加工中心VMC-01', '2025-01-01', '08:00:00', '17:30:00', 570, '正常', 80, 220.00, '李四', NULL, '设备运行正常，完成生产任务', '2026-01-10 22:12:39', '2026-01-10 22:12:39');
INSERT INTO `mes_equipment_run_record` VALUES (3, 3, 'EQ003', '注塑机ZJ-01', '2025-01-01', '08:00:00', '16:00:00', 480, '正常', 500, 350.00, '王五', NULL, '设备运行正常，完成生产任务', '2026-01-10 22:12:39', '2026-01-10 22:12:39');
INSERT INTO `mes_equipment_run_record` VALUES (4, 4, 'EQ004', '激光切割机LG-01', '2025-01-01', '08:30:00', '17:00:00', 510, '正常', 200, 85.50, '赵六', NULL, '设备运行正常，完成生产任务', '2026-01-10 22:12:39', '2026-01-10 22:12:39');
INSERT INTO `mes_equipment_run_record` VALUES (5, 5, 'EQ005', '压力机YL-01', '2025-01-01', '08:00:00', '17:00:00', 540, '正常', 300, 280.00, '孙七', NULL, '设备运行正常，完成生产任务', '2026-01-10 22:12:39', '2026-01-10 22:12:39');
INSERT INTO `mes_equipment_run_record` VALUES (6, 6, 'EQ006', '三坐标测量机CMM-01', '2025-01-02', '09:00:00', '17:00:00', 480, '正常', 50, 18.50, '周八', NULL, '设备运行正常，完成检测任务', '2026-01-10 22:13:06', '2026-01-10 22:13:06');
INSERT INTO `mes_equipment_run_record` VALUES (7, 7, 'EQ007', '硬度计HD-01', '2025-01-02', '09:00:00', '12:00:00', 180, '正常', 30, 2.50, '吴九', NULL, '设备运行正常，完成检测任务', '2026-01-10 22:13:06', '2026-01-10 22:13:06');
INSERT INTO `mes_equipment_run_record` VALUES (8, 8, 'EQ008', '叉车FC-01', '2025-01-02', '08:00:00', '17:00:00', 540, '正常', 80, 220.00, '郑十', NULL, '车辆运行正常，完成运输任务', '2026-01-10 22:13:06', '2026-01-10 22:13:06');
INSERT INTO `mes_equipment_run_record` VALUES (9, 9, 'EQ009', '空压机KY-01', '2025-01-02', '08:00:00', '17:00:00', 540, '正常', 0, 680.00, '冯十一', NULL, '设备运行正常，供气稳定', '2026-01-10 22:13:06', '2026-01-10 22:13:06');
INSERT INTO `mes_equipment_run_record` VALUES (10, 10, 'EQ010', '行车XH-01', '2025-01-02', '08:00:00', '17:00:00', 540, '正常', 60, 185.00, '陈十二', NULL, '设备运行正常，完成吊装任务', '2026-01-10 22:13:06', '2026-01-10 22:13:06');

-- ----------------------------
-- Table structure for mes_material
-- ----------------------------
DROP TABLE IF EXISTS `mes_material`;
CREATE TABLE `mes_material`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `material_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `specification` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '??',
  `status` tinyint NULL DEFAULT 1 COMMENT '?? 1-?? 0-??',
  `stock_quantity` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '????',
  `safety_stock` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '????',
  `unit_price` decimal(18, 2) NULL DEFAULT 0.00 COMMENT '??',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_material_code`(`material_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 92 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_material
-- ----------------------------
INSERT INTO `mes_material` VALUES (72, 'M001', '钢材Q235', '原材料', 'φ162000mm', '根', 1, 1000.00, 100.00, 25.50, '建筑用钢材', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (73, 'M002', '钢材Q345', '原材料', 'φ203000mm', '根', 1, 800.00, 80.00, 35.80, '高强度钢材', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (74, 'M003', '铝材6061', '原材料', '10101000mm', '根', 1, 500.00, 50.00, 45.00, '轻质铝合金', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (75, 'M004', '不锈钢304', '原材料', 'φ252000mm', '根', 1, 300.00, 30.00, 68.00, '耐腐蚀钢材', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (76, 'M005', '铜材T2', '原材料', 'φ101000mm', '根', 1, 200.00, 20.00, 85.00, '导电材料', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (77, 'M006', '塑料ABS', '原材料', '10010010mm', '块', 1, 1500.00, 150.00, 8.50, '工程塑料', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (78, 'M007', '塑料PVC', '原材料', '2002005mm', '块', 1, 1200.00, 120.00, 6.20, '通用塑料', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (79, 'M008', '橡胶NBR', '原材料', 'φ5010mm', '个', 1, 800.00, 80.00, 12.00, '耐油橡胶', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (80, 'M009', '螺丝M6', '紧固件', 'M620mm', '个', 1, 5000.00, 500.00, 0.15, '标准螺丝', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (81, 'M010', '螺母M6', '紧固件', 'M6', '个', 1, 5000.00, 500.00, 0.10, '标准螺母', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (82, 'M011', '垫片φ6', '紧固件', 'φ6mm', '个', 1, 5000.00, 500.00, 0.05, '平垫片', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (83, 'M012', '轴承6204', '零部件', '6204', '个', 1, 200.00, 20.00, 25.00, '深沟球轴承', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (84, 'M013', '齿轮Z20', '零部件', '模数2，齿数20', '个', 1, 100.00, 10.00, 45.00, '传动齿轮', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (85, 'M014', '电机Y2-90L-4', '零部件', '1.5KW', '台', 1, 50.00, 5.00, 580.00, '三相异步电机', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (86, 'M015', '润滑油L-HM46', '辅料', '4L/桶', '桶', 1, 100.00, 10.00, 85.00, '抗磨液压油', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (87, 'M016', '切削液', '辅料', '20L/桶', '桶', 1, 50.00, 5.00, 120.00, '金属加工液', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (88, 'M017', '清洗剂', '辅料', '5L/桶', '桶', 1, 80.00, 8.00, 45.00, '工业清洗剂', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (89, 'M018', '焊条J422', '辅料', 'φ3.2mm', 'kg', 1, 200.00, 20.00, 15.00, '结构钢焊条', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (90, 'M019', '保护膜', '辅料', '宽1.2m', '卷', 1, 30.00, 3.00, 35.00, '表面保护膜', '2026-01-10 17:27:41', '2026-01-10 17:27:41');
INSERT INTO `mes_material` VALUES (91, 'M020', '包装箱', '辅料', '500400300mm', '个', 1, 500.00, 50.00, 8.00, '运输包装箱', '2026-01-10 17:27:41', '2026-01-10 17:27:41');

-- ----------------------------
-- Table structure for mes_material_inbound
-- ----------------------------
DROP TABLE IF EXISTS `mes_material_inbound`;
CREATE TABLE `mes_material_inbound`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '入库单ID',
  `inbound_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '入库单号',
  `material_id` bigint NOT NULL COMMENT '物料ID',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料名称',
  `material_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料类型',
  `specification` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '单位',
  `inbound_quantity` decimal(18, 2) NOT NULL COMMENT '入库数量',
  `unit_price` decimal(18, 2) NOT NULL DEFAULT 0.00 COMMENT '单价',
  `total_price` decimal(18, 2) NOT NULL DEFAULT 0.00 COMMENT '总金额',
  `supplier` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '供应商',
  `inbound_date` date NOT NULL COMMENT '入库日期',
  `inbound_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '入库类型',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态 1-已入库 0-已取消',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_inbound_no`(`inbound_no` ASC) USING BTREE,
  INDEX `idx_material_id`(`material_id` ASC) USING BTREE,
  INDEX `idx_inbound_date`(`inbound_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '物料入库表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_material_inbound
-- ----------------------------
INSERT INTO `mes_material_inbound` VALUES (1, 'IN20260105001', 72, 'M001', '钢材Q235', '原材料', 'φ162000mm', '根', 500.00, 25.50, 12750.00, '上海钢铁厂', '2026-01-05', '采购入库', '张三', 1, '第一批采购', '2026-01-10 19:53:17', '2026-01-10 19:53:17');
INSERT INTO `mes_material_inbound` VALUES (2, 'IN20260106001', 73, 'M002', '钢材Q345', '原材料', 'φ203000mm', '根', 300.00, 35.80, 10740.00, '北京钢铁厂', '2026-01-06', '采购入库', '李四', 1, '紧急采购', '2026-01-10 19:53:17', '2026-01-10 19:53:17');
INSERT INTO `mes_material_inbound` VALUES (3, 'IN20260107001', 74, 'M003', '铝材6061', '原材料', '10101000mm', '根', 200.00, 45.00, 9000.00, '广州铝材厂', '2026-01-07', '采购入库', '王五', 1, '常规采购', '2026-01-10 19:53:17', '2026-01-10 19:53:17');
INSERT INTO `mes_material_inbound` VALUES (4, 'IN20260108001', 75, 'M004', '不锈钢304', '原材料', 'φ252000mm', '根', 150.00, 68.00, 10200.00, '深圳不锈钢厂', '2026-01-08', '采购入库', '赵六', 1, '质量合格', '2026-01-10 19:53:17', '2026-01-10 19:53:17');
INSERT INTO `mes_material_inbound` VALUES (5, 'IN20260109001', 76, 'M005', '铜材T2', '原材料', 'φ101000mm', '根', 100.00, 85.00, 8500.00, '天津铜材厂', '2026-01-09', '采购入库', '孙七', 1, '优质铜材', '2026-01-10 19:53:17', '2026-01-10 19:53:17');

-- ----------------------------
-- Table structure for mes_material_outbound
-- ----------------------------
DROP TABLE IF EXISTS `mes_material_outbound`;
CREATE TABLE `mes_material_outbound`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '出库单ID',
  `outbound_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '出库单号',
  `material_id` bigint NOT NULL COMMENT '物料ID',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料名称',
  `material_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料类型',
  `specification` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '单位',
  `outbound_quantity` decimal(18, 2) NOT NULL COMMENT '出库数量',
  `unit_price` decimal(18, 2) NOT NULL DEFAULT 0.00 COMMENT '单价',
  `total_price` decimal(18, 2) NOT NULL DEFAULT 0.00 COMMENT '总金额',
  `receiver` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '接收人',
  `outbound_date` date NOT NULL COMMENT '出库日期',
  `outbound_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '出库类型',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态 1-已出库 0-已取消',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_outbound_no`(`outbound_no` ASC) USING BTREE,
  INDEX `idx_material_id`(`material_id` ASC) USING BTREE,
  INDEX `idx_outbound_date`(`outbound_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '物料出库表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_material_outbound
-- ----------------------------
INSERT INTO `mes_material_outbound` VALUES (1, 'OUT20260108001', 72, 'M001', '钢材Q235', '原材料', 'φ162000mm', '根', 200.00, 25.50, 5100.00, '生产一部', '2026-01-08', '生产出库', '张三', 1, '生产领用', '2026-01-10 19:54:12', '2026-01-10 19:54:12');
INSERT INTO `mes_material_outbound` VALUES (2, 'OUT20260109001', 73, 'M002', '钢材Q345', '原材料', 'φ203000mm', '根', 150.00, 35.80, 5370.00, '生产二部', '2026-01-09', '生产出库', '李四', 1, '紧急生产', '2026-01-10 19:54:12', '2026-01-10 19:54:12');
INSERT INTO `mes_material_outbound` VALUES (3, 'OUT20260110001', 74, 'M003', '铝材6061', '原材料', '10101000mm', '根', 100.00, 45.00, 4500.00, '生产三部', '2026-01-10', '生产出库', '王五', 1, '常规生产', '2026-01-10 19:54:12', '2026-01-10 19:54:12');
INSERT INTO `mes_material_outbound` VALUES (4, 'OUT20260110002', 75, 'M004', '不锈钢304', '原材料', 'φ252000mm', '根', 80.00, 68.00, 5440.00, '生产一部', '2026-01-10', '领料出库', '赵六', 1, '领料单号P001', '2026-01-10 19:54:12', '2026-01-10 19:54:12');
INSERT INTO `mes_material_outbound` VALUES (5, 'OUT20260110003', 76, 'M005', '铜材T2', '原材料', 'φ101000mm', '根', 50.00, 85.00, 4250.00, '生产二部', '2026-01-10', '销售出库', '孙七', 1, '客户订单C001', '2026-01-10 19:54:12', '2026-01-10 19:54:12');

-- ----------------------------
-- Table structure for mes_material_stock
-- ----------------------------
DROP TABLE IF EXISTS `mes_material_stock`;
CREATE TABLE `mes_material_stock`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '库存ID',
  `material_id` bigint NOT NULL COMMENT '物料ID',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料编码',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料名称',
  `material_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '物料类型',
  `specification` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格型号',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '单位',
  `current_quantity` decimal(18, 2) NOT NULL DEFAULT 0.00 COMMENT '当前库存',
  `safety_stock` decimal(18, 2) NOT NULL DEFAULT 0.00 COMMENT '安全库存',
  `warehouse_location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '仓库位置',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态 1-正常 0-停用',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_material_id`(`material_id` ASC) USING BTREE,
  INDEX `idx_material_code`(`material_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 32 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '物料库存表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_material_stock
-- ----------------------------
INSERT INTO `mes_material_stock` VALUES (1, 72, 'M001', '钢材Q235', '原材料', 'φ162000mm', '根', 1000.00, 100.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (2, 73, 'M002', '钢材Q345', '原材料', 'φ203000mm', '根', 800.00, 80.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (3, 74, 'M003', '铝材6061', '原材料', '10101000mm', '根', 500.00, 50.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (4, 75, 'M004', '不锈钢304', '原材料', 'φ252000mm', '根', 300.00, 30.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (5, 76, 'M005', '铜材T2', '原材料', 'φ101000mm', '根', 200.00, 20.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (6, 77, 'M006', '塑料ABS', '原材料', '10010010mm', '块', 1500.00, 150.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (7, 78, 'M007', '塑料PVC', '原材料', '2002005mm', '块', 1200.00, 120.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (8, 79, 'M008', '橡胶NBR', '原材料', 'φ5010mm', '个', 800.00, 80.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (9, 80, 'M009', '螺丝M6', '紧固件', 'M620mm', '个', 5000.00, 500.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (10, 81, 'M010', '螺母M6', '紧固件', 'M6', '个', 5000.00, 500.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (11, 82, 'M011', '垫片φ6', '紧固件', 'φ6mm', '个', 5000.00, 500.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (12, 83, 'M012', '轴承6204', '零部件', '6204', '个', 200.00, 20.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (13, 84, 'M013', '齿轮Z20', '零部件', '模数2，齿数20', '个', 100.00, 10.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (14, 85, 'M014', '电机Y2-90L-4', '零部件', '1.5KW', '台', 50.00, 5.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (15, 86, 'M015', '润滑油L-HM46', '辅料', '4L/桶', '桶', 100.00, 10.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (16, 87, 'M016', '切削液', '辅料', '20L/桶', '桶', 50.00, 5.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (17, 88, 'M017', '清洗剂', '辅料', '5L/桶', '桶', 80.00, 8.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (18, 89, 'M018', '焊条J422', '辅料', 'φ3.2mm', 'kg', 200.00, 20.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (19, 90, 'M019', '保护膜', '辅料', '宽1.2m', '卷', 30.00, 3.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');
INSERT INTO `mes_material_stock` VALUES (20, 91, 'M020', '包装箱', '辅料', '500400300mm', '个', 500.00, 50.00, NULL, 1, NULL, '2026-01-10 19:25:22', '2026-01-10 19:25:22');

-- ----------------------------
-- Table structure for mes_production_order
-- ----------------------------
DROP TABLE IF EXISTS `mes_production_order`;
CREATE TABLE `mes_production_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '订单编号',
  `product_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '产品名称',
  `product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品编码',
  `product_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品类型',
  `specification` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '规格型号',
  `plan_quantity` int NOT NULL COMMENT '计划数量',
  `completed_quantity` int NULL DEFAULT 0 COMMENT '完成数量',
  `unit_price` decimal(10, 2) NULL DEFAULT NULL COMMENT '单价',
  `total_amount` decimal(12, 2) NULL DEFAULT NULL COMMENT '总金额',
  `plan_start_date` date NULL DEFAULT NULL COMMENT '计划开始日期',
  `plan_end_date` date NULL DEFAULT NULL COMMENT '计划结束日期',
  `actual_start_date` date NULL DEFAULT NULL COMMENT '实际开始日期',
  `actual_end_date` date NULL DEFAULT NULL COMMENT '实际结束日期',
  `customer_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '客户ID',
  `customer_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '客户名称',
  `priority` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '中' COMMENT '优先级：高/中/低',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待生产' COMMENT '状态：待生产/生产中/已完成/已取消',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_order_no`(`order_no` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '生产订单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_production_order
-- ----------------------------
INSERT INTO `mes_production_order` VALUES (1, 'PO2026011001', '精密齿轮', 'P001', '零部件', '模数2，齿数20', 101, 0, 45.00, 4545.00, '2026-01-10', '2026-01-15', NULL, NULL, 'C001', '上海机械制造有限公司', '高', '待生产', '张三', '紧急订单', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_order` VALUES (2, 'PO2026011002', '传动轴', 'P002', '零部件', 'φ50×300mm', 50, 0, 120.00, 6000.00, '2026-01-12', '2026-01-20', NULL, NULL, 'C002', '北京汽车配件厂', '中', '待生产', '李四', '常规订单', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_order` VALUES (3, 'PO2026011003', '电机外壳', 'P003', '零部件', 'Y2-90L-4', 200, 0, 85.00, 17000.00, '2026-01-15', '2026-01-25', NULL, NULL, 'C003', '深圳电机厂', '中', '待生产', '王五', '批量订单', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_order` VALUES (4, 'PO2026011004', '轴承座', 'P004', '零部件', '6204型', 80, 0, 35.00, 2800.00, '2026-01-18', '2026-01-22', NULL, NULL, 'C004', '广州轴承公司', '低', '待生产', '赵六', '补充订单', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_order` VALUES (5, 'PO2026011005', '变速箱总成', 'P005', '成品', 'ZT-200型', 20, 0, 2500.00, 50000.00, '2026-01-20', '2026-02-10', NULL, NULL, 'C005', '江苏汽车集团', '高', '待生产', '钱七', '大额订单', '2026-01-10 20:30:00', '2026-01-10 20:30:00');

-- ----------------------------
-- Table structure for mes_production_process
-- ----------------------------
DROP TABLE IF EXISTS `mes_production_process`;
CREATE TABLE `mes_production_process`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `process_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '工序编码',
  `process_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '工序名称',
  `process_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工序类型：加工工序/装配工序/检验工序/包装工序',
  `product_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品类型',
  `sequence` int NULL DEFAULT 1 COMMENT '工序顺序',
  `equipment_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备ID',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备名称',
  `standard_time` int NULL DEFAULT NULL COMMENT '标准时间(分钟)',
  `standard_cost` decimal(10, 2) NULL DEFAULT NULL COMMENT '标准成本',
  `quality_standard` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '质量标准',
  `operation_guide` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '操作指导',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '启用' COMMENT '状态：启用/停用',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_process_code`(`process_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '生产工序表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_production_process
-- ----------------------------
INSERT INTO `mes_production_process` VALUES (1, 'PR001', '下料工序', '加工工序', '通用', 1, 'EQ001', '数控切割机', 15, 8.50, '尺寸偏差±0.5mm，切口平整', '1.检查材料规格\n2.设定切割参数\n3.执行切割\n4.检查切口质量', '启用', '第一道工序', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (2, 'PR002', '粗加工工序', '加工工序', '通用', 2, 'EQ002', '普通车床', 30, 15.00, '尺寸公差±0.1mm，表面粗糙度Ra3.2', '1.装夹工件\n2.设定转速和进给\n3.粗加工\n4.测量尺寸', '启用', '去除大部分余量', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (3, 'PR003', '精加工工序', '加工工序', '精密件', 3, 'EQ003', '数控车床', 45, 25.00, '尺寸公差±0.02mm，表面粗糙度Ra1.6', '1.精车外圆\n2.精车内孔\n3.精车端面\n4.倒角去毛刺', '启用', '精密加工工序', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (4, 'PR004', '热处理工序', '加工工序', '通用', 4, 'EQ004', '热处理炉', 60, 30.00, '硬度HRC45-50，无裂纹', '1.预热处理\n2.淬火处理\n3.回火处理\n4.硬度检测', '启用', '提高材料性能', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (5, 'PR005', '装配工序', '装配工序', '成品', 5, 'EQ005', '装配工作台', 90, 40.00, '配合间隙符合图纸要求，转动灵活', '1.清洁零件\n2.按顺序装配\n3.调整间隙\n4.紧固螺栓', '启用', '成品装配', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (6, 'PR006', '检验工序', '检验工序', '通用', 6, 'EQ006', '三坐标测量仪', 20, 12.00, '各项指标符合技术要求', '1.外观检查\n2.尺寸测量\n3.性能测试\n4.填写检验报告', '启用', '质量检验', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (7, 'PR007', '包装工序', '包装工序', '成品', 7, 'EQ007', '包装机', 15, 6.00, '包装完好，标识清晰', '1.清洁产品\n2.放入包装箱\n3.填充缓冲材料\n4.封箱贴标', '启用', '成品包装', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_process` VALUES (8, 'PR008', '表面处理工序', '加工工序', '通用', 3, 'EQ008', '喷砂机', 25, 18.00, '表面均匀无缺陷', '1.表面清洁\n2.喷砂处理\n3.表面检查\n4.防锈处理', '启用', '表面处理', '2026-01-10 20:30:00', '2026-01-10 20:30:00');

-- ----------------------------
-- Table structure for mes_production_record
-- ----------------------------
DROP TABLE IF EXISTS `mes_production_record`;
CREATE TABLE `mes_production_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `record_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '记录编号',
  `order_id` bigint NULL DEFAULT NULL COMMENT '订单ID',
  `order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '订单编号',
  `product_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品名称',
  `product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '产品编码',
  `process_id` bigint NULL DEFAULT NULL COMMENT '工序ID',
  `process_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工序名称',
  `process_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工序编码',
  `produced_quantity` int NULL DEFAULT 0 COMMENT '生产数量',
  `qualified_quantity` int NULL DEFAULT 0 COMMENT '合格数量',
  `defective_quantity` int NULL DEFAULT 0 COMMENT '不合格数量',
  `qualified_rate` decimal(5, 2) NULL DEFAULT NULL COMMENT '合格率(%)',
  `equipment_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备ID',
  `equipment_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '设备名称',
  `operator_id` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人ID',
  `operator_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人姓名',
  `start_time` datetime NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` datetime NULL DEFAULT NULL COMMENT '结束时间',
  `actual_time` int NULL DEFAULT NULL COMMENT '实际用时(分钟)',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '进行中' COMMENT '状态：进行中/已完成/已取消',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_record_no`(`record_no` ASC) USING BTREE,
  INDEX `idx_order_id`(`order_id` ASC) USING BTREE,
  INDEX `idx_process_id`(`process_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '生产记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_production_record
-- ----------------------------
INSERT INTO `mes_production_record` VALUES (1, 'REC20260110001', 1, 'PO2026011001', '精密齿轮', 'P001', 1, '下料工序', 'PR001', 100, 98, 2, 98.00, 'EQ001', '数控切割机', 'U001', '张三', '2026-01-10 08:00:00', '2026-01-10 08:15:00', 15, '已完成', '正常生产', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (2, 'REC20260110002', 1, 'PO2026011001', '精密齿轮', 'P001', 2, '粗加工工序', 'PR002', 100, 97, 3, 97.00, 'EQ002', '普通车床', 'U002', '李四', '2026-01-10 08:30:00', '2026-01-10 09:00:00', 30, '已完成', '加工正常', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (3, 'REC20260110003', 1, 'PO2026011001', '精密齿轮', 'P001', 3, '精加工工序', 'PR003', 100, 96, 4, 96.00, 'EQ003', '数控车床', 'U003', '王五', '2026-01-10 09:30:00', '2026-01-10 10:15:00', 45, '已完成', '精度达标', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (4, 'REC20260110004', 2, 'PO2026011002', '传动轴', 'P002', 1, '下料工序', 'PR001', 50, 50, 0, 100.00, 'EQ001', '数控切割机', 'U001', '张三', '2026-01-10 10:00:00', '2026-01-10 10:15:00', 15, '已完成', '质量良好', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (5, 'REC20260110005', 2, 'PO2026011002', '传动轴', 'P002', 2, '粗加工工序', 'PR002', 50, 49, 1, 98.00, 'EQ002', '普通车床', 'U002', '李四', '2026-01-10 10:30:00', '2026-01-10 11:00:00', 30, '已完成', '正常加工', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (6, 'REC20260110006', 3, 'PO2026011003', '电机外壳', 'P003', 1, '下料工序', 'PR001', 200, 198, 2, 99.00, 'EQ001', '数控切割机', 'U004', '赵六', '2026-01-10 11:00:00', '2026-01-10 11:30:00', 30, '已完成', '批量生产', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (7, 'REC20260110007', 3, 'PO2026011003', '电机外壳', 'P003', 8, '表面处理工序', 'PR008', 200, 197, 3, 98.50, 'EQ008', '喷砂机', 'U005', '钱七', '2026-01-10 12:00:00', '2026-01-10 12:50:00', 50, '已完成', '表面处理完成', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (8, 'REC20260110008', 4, 'PO2026011004', '轴承座', 'P004', 1, '下料工序', 'PR001', 80, 80, 0, 100.00, 'EQ001', '数控切割机', 'U001', '张三', '2026-01-10 13:00:00', '2026-01-10 13:20:00', 20, '已完成', '质量优秀', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (9, 'REC20260110009', 5, 'PO2026011005', '变速箱总成', 'P005', 5, '装配工序', 'PR005', 20, 19, 1, 95.00, 'EQ005', '装配工作台', 'U006', '孙八', '2026-01-10 14:00:00', '2026-01-10 15:30:00', 90, '已完成', '装配完成', '2026-01-10 20:30:00', '2026-01-10 20:30:00');
INSERT INTO `mes_production_record` VALUES (10, 'REC20260110010', 5, 'PO2026011005', '变速箱总成', 'P005', 6, '检验工序', 'PR006', 20, 20, 0, 100.00, 'EQ006', '三坐标测量仪', 'U007', '周九', '2026-01-10 15:45:00', '2026-01-10 16:05:00', 20, '已完成', '检验合格', '2026-01-10 20:30:00', '2026-01-10 20:30:00');

-- ----------------------------
-- Table structure for mes_quality_inspection
-- ----------------------------
DROP TABLE IF EXISTS `mes_quality_inspection`;
CREATE TABLE `mes_quality_inspection`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `inspection_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '检验编号',
  `inspection_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '检验名称',
  `inspection_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验类型：来料检验/过程检验/成品检验/出货检验',
  `related_order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '关联订单编号',
  `related_batch_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '关联批次号',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '物料编码',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '物料名称',
  `inspection_standard` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验标准',
  `inspection_method` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验方法',
  `inspection_items` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验项目',
  `inspection_date` date NULL DEFAULT NULL COMMENT '检验日期',
  `inspection_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验人',
  `inspection_result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验结果：合格/不合格/待检验',
  `qualified_items` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '合格项目',
  `unqualified_items` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '不合格项目',
  `qualified_count` int NULL DEFAULT 0 COMMENT '合格数量',
  `unqualified_count` int NULL DEFAULT 0 COMMENT '不合格数量',
  `handling_measures` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处理措施',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT '待检验' COMMENT '状态：待检验/检验中/已完成',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_inspection_no`(`inspection_no` ASC) USING BTREE,
  INDEX `idx_related_order_no`(`related_order_no` ASC) USING BTREE,
  INDEX `idx_material_code`(`material_code` ASC) USING BTREE,
  INDEX `idx_inspection_date`(`inspection_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '质量检验表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_quality_inspection
-- ----------------------------
INSERT INTO `mes_quality_inspection` VALUES (1, 'QI2026011101', '精密齿轮来料检验', '来料检验', 'PO2026011001', 'BATCH001', 'M001', '齿轮毛坯', 'GB/T 10095-2008', '三坐标测量', '齿形误差、齿向误差、齿距误差', '2026-01-11', '张三', '合格', '齿形误差、齿向误差、齿距误差', '', 100, 0, '入库', '符合标准', '已完成', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_inspection` VALUES (2, 'QI2026011102', '传动轴过程检验', '过程检验', 'PO2026011002', 'BATCH002', 'M002', '轴类材料', 'GB/T 1800.2-2009', '卡尺测量', '直径、长度、圆度', '2026-01-11', '李四', '不合格', '直径', '长度、圆度', 45, 5, '返工', '长度尺寸超差', '已完成', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_inspection` VALUES (3, 'QI2026011103', '电机外壳成品检验', '成品检验', 'PO2026011003', 'BATCH003', 'M003', '电机外壳', 'GB/T 1804-2000', '综合检验', '外观、尺寸、性能', '2026-01-11', '王五', '合格', '外观、尺寸、性能', '', 200, 0, '入库', '各项指标符合要求', '已完成', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_inspection` VALUES (4, 'QI2026011104', '轴承座来料检验', '来料检验', 'PO2026011004', 'BATCH004', 'M004', '轴承座毛坯', 'GB/T 274-2000', '专用量具', '内径、外径、宽度', '2026-01-11', '赵六', '合格', '内径、外径、宽度', '', 80, 0, '入库', '符合图纸要求', '已完成', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_inspection` VALUES (5, 'QI2026011105', '变速箱总成出货检验', '出货检验', 'PO2026011005', 'BATCH005', 'M005', '变速箱总成', 'GB/T 3480-1997', '综合测试', '传动效率、噪音、密封性', '2026-01-11', '钱七', '待检验', '', '', 0, 0, '', '待检验', '待检验', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');

-- ----------------------------
-- Table structure for mes_quality_record
-- ----------------------------
DROP TABLE IF EXISTS `mes_quality_record`;
CREATE TABLE `mes_quality_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `record_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '记录编号',
  `inspection_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验编号',
  `inspection_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验名称',
  `related_order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '关联订单编号',
  `related_batch_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '关联批次号',
  `material_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '物料编码',
  `material_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '物料名称',
  `inspection_item` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '检验项目',
  `inspection_standard` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验标准',
  `actual_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '实际值',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '单位',
  `inspection_result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '检验结果：合格/不合格',
  `qualified_status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '合格状态：合格/不合格',
  `unqualified_reason` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '不合格原因',
  `handling_measures` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '处理措施',
  `responsible_person` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '责任人',
  `record_date` date NULL DEFAULT NULL COMMENT '记录日期',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_record_no`(`record_no` ASC) USING BTREE,
  INDEX `idx_inspection_no`(`inspection_no` ASC) USING BTREE,
  INDEX `idx_related_order_no`(`related_order_no` ASC) USING BTREE,
  INDEX `idx_material_code`(`material_code` ASC) USING BTREE,
  INDEX `idx_record_date`(`record_date` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 13 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '质量检验记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of mes_quality_record
-- ----------------------------
INSERT INTO `mes_quality_record` VALUES (1, 'QR2026011101', 'QI2026011101', '精密齿轮来料检验', 'PO2026011001', 'BATCH001', 'M001', '齿轮毛坯', '齿形误差', '≤0.005mm', '0.003mm', 'mm', '合格', '合格', '', '', '张三', '2026-01-11', '符合标准', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (2, 'QR2026011102', 'QI2026011101', '精密齿轮来料检验', 'PO2026011001', 'BATCH001', 'M001', '齿轮毛坯', '齿向误差', '≤0.006mm', '0.004mm', 'mm', '合格', '合格', '', '', '张三', '2026-01-11', '符合标准', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (3, 'QR2026011103', 'QI2026011101', '精密齿轮来料检验', 'PO2026011001', 'BATCH001', 'M001', '齿轮毛坯', '齿距误差', '≤0.008mm', '0.005mm', 'mm', '合格', '合格', '', '', '张三', '2026-01-11', '符合标准', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (4, 'QR2026011104', 'QI2026011102', '传动轴过程检验', 'PO2026011002', 'BATCH002', 'M002', '轴类材料', '直径', '50±0.1mm', '50.15mm', 'mm', '合格', '合格', '', '', '李四', '2026-01-11', '符合公差', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (5, 'QR2026011105', 'QI2026011102', '传动轴过程检验', 'PO2026011002', 'BATCH002', 'M002', '轴类材料', '长度', '300±0.5mm', '301.2mm', 'mm', '不合格', '不合格', '加工尺寸超差', '返工处理', '李四', '2026-01-11', '超差1.2mm', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (6, 'QR2026011106', 'QI2026011102', '传动轴过程检验', 'PO2026011002', 'BATCH002', 'M002', '轴类材料', '圆度', '≤0.02mm', '0.015mm', 'mm', '合格', '合格', '', '', '李四', '2026-01-11', '符合要求', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (7, 'QR2026011107', 'QI2026011103', '电机外壳成品检验', 'PO2026011003', 'BATCH003', 'M003', '电机外壳', '外观', '无划痕、无变形', '合格', '', '合格', '合格', '', '', '王五', '2026-01-11', '外观良好', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (8, 'QR2026011108', 'QI2026011103', '电机外壳成品检验', 'PO2026011003', 'BATCH003', 'M003', '电机外壳', '尺寸', '符合图纸', '合格', '', '合格', '合格', '', '', '王五', '2026-01-11', '尺寸合格', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (9, 'QR2026011109', 'QI2026011103', '电机外壳成品检验', 'PO2026011003', 'BATCH003', 'M003', '电机外壳', '性能', '绝缘电阻≥100MΩ', '150MΩ', 'MΩ', '合格', '合格', '', '', '王五', '2026-01-11', '性能达标', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (10, 'QR2026011110', 'QI2026011104', '轴承座来料检验', 'PO2026011004', 'BATCH004', 'M004', '轴承座毛坯', '内径', '20+0.021+0mm', '20.015mm', 'mm', '合格', '合格', '', '', '赵六', '2026-01-11', '符合要求', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (11, 'QR2026011111', 'QI2026011104', '轴承座来料检验', 'PO2026011004', 'BATCH004', 'M004', '轴承座毛坯', '外径', '47-0.016-0.039mm', '46.970mm', 'mm', '合格', '合格', '', '', '赵六', '2026-01-11', '符合要求', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');
INSERT INTO `mes_quality_record` VALUES (12, 'QR2026011112', 'QI2026011104', '轴承座来料检验', 'PO2026011004', 'BATCH004', 'M004', '轴承座毛坯', '宽度', '14-0.1-0.2mm', '13.85mm', 'mm', '合格', '合格', '', '', '赵六', '2026-01-11', '符合要求', '2026-01-11 20:30:00', '2026-01-11 20:30:00', 'admin', 'admin');

-- ----------------------------
-- Table structure for prod_order
-- ----------------------------
DROP TABLE IF EXISTS `prod_order`;
CREATE TABLE `prod_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `product_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `quantity` decimal(10, 2) NOT NULL COMMENT '????',
  `unit` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `plan_start_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `plan_end_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `actual_start_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `actual_end_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'PENDING' COMMENT '???PENDING-????PRODUCING-????COMPLETED-????CANCELLED-???',
  `priority` tinyint NULL DEFAULT 1 COMMENT '????1-??2-??3-?',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_order_no`(`order_no` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of prod_order
-- ----------------------------

-- ----------------------------
-- Table structure for prod_process
-- ----------------------------
DROP TABLE IF EXISTS `prod_process`;
CREATE TABLE `prod_process`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `process_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `process_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `version` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `status` tinyint NULL DEFAULT 1 COMMENT '???1-???0-??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_process_code`(`process_code` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of prod_process
-- ----------------------------

-- ----------------------------
-- Table structure for prod_process_step
-- ----------------------------
DROP TABLE IF EXISTS `prod_process_step`;
CREATE TABLE `prod_process_step`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `process_id` bigint NOT NULL COMMENT '??ID',
  `step_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `step_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `step_order` int NOT NULL COMMENT '????',
  `workstation_id` bigint NULL DEFAULT NULL COMMENT '???ID',
  `standard_time` decimal(10, 2) NULL DEFAULT NULL COMMENT '????????',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_process_id`(`process_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '???' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of prod_process_step
-- ----------------------------

-- ----------------------------
-- Table structure for prod_progress
-- ----------------------------
DROP TABLE IF EXISTS `prod_progress`;
CREATE TABLE `prod_progress`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `work_order_id` bigint NOT NULL COMMENT '??ID',
  `process_id` bigint NOT NULL COMMENT '??ID',
  `step_id` bigint NOT NULL COMMENT '??ID',
  `step_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'PENDING' COMMENT '???PENDING-????PRODUCING-????COMPLETED-???',
  `quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `qualified_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `unqualified_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '?????',
  `start_time` datetime NULL DEFAULT NULL COMMENT '????',
  `end_time` datetime NULL DEFAULT NULL COMMENT '????',
  `operator` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_work_order_id`(`work_order_id` ASC) USING BTREE,
  INDEX `idx_process_id`(`process_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of prod_progress
-- ----------------------------

-- ----------------------------
-- Table structure for prod_work_order
-- ----------------------------
DROP TABLE IF EXISTS `prod_work_order`;
CREATE TABLE `prod_work_order`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `work_order_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `order_id` bigint NOT NULL COMMENT '??ID',
  `product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `product_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `quantity` decimal(10, 2) NOT NULL COMMENT '????',
  `completed_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'PENDING' COMMENT '???PENDING-????PRODUCING-????COMPLETED-????CANCELLED-???',
  `plan_start_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `plan_end_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `actual_start_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `actual_end_time` datetime NULL DEFAULT NULL COMMENT '??????',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_work_order_no`(`work_order_no` ASC) USING BTREE,
  INDEX `idx_order_id`(`order_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of prod_work_order
-- ----------------------------

-- ----------------------------
-- Table structure for ql_inspection
-- ----------------------------
DROP TABLE IF EXISTS `ql_inspection`;
CREATE TABLE `ql_inspection`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `inspection_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `order_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `work_order_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `product_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `product_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `inspection_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '?????INCOMING-?????PROCESS-?????FINAL-????',
  `inspection_date` datetime NULL DEFAULT NULL COMMENT '????',
  `inspector` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `sample_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `qualified_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '????',
  `unqualified_quantity` decimal(10, 2) NULL DEFAULT 0.00 COMMENT '?????',
  `qualified_rate` decimal(5, 2) NULL DEFAULT 0.00 COMMENT '???',
  `result` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'QUALIFIED' COMMENT '?????QUALIFIED-???UNQUALIFIED-???',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_inspection_no`(`inspection_no` ASC) USING BTREE,
  INDEX `idx_order_id`(`order_id` ASC) USING BTREE,
  INDEX `idx_work_order_id`(`work_order_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ql_inspection
-- ----------------------------

-- ----------------------------
-- Table structure for ql_issue
-- ----------------------------
DROP TABLE IF EXISTS `ql_issue`;
CREATE TABLE `ql_issue`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '??ID',
  `issue_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `order_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `work_order_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `inspection_id` bigint NULL DEFAULT NULL COMMENT '??ID',
  `issue_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `issue_level` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'NORMAL' COMMENT '?????LOW-??NORMAL-??HIGH-??CRITICAL-??',
  `issue_description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `root_cause` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `corrective_action` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `preventive_action` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '????',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'OPEN' COMMENT '???OPEN-????CLOSED-???',
  `reporter` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `handler` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '???',
  `report_time` datetime NULL DEFAULT NULL COMMENT '????',
  `close_time` datetime NULL DEFAULT NULL COMMENT '????',
  `remark` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  `create_by` bigint NULL DEFAULT NULL COMMENT '???',
  `update_by` bigint NULL DEFAULT NULL COMMENT '???',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_issue_no`(`issue_no` ASC) USING BTREE,
  INDEX `idx_order_id`(`order_id` ASC) USING BTREE,
  INDEX `idx_work_order_id`(`work_order_id` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ql_issue
-- ----------------------------

-- ----------------------------
-- Table structure for sys_dept
-- ----------------------------
DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '部门ID',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父部门ID',
  `dept_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '部门名称',
  `dept_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '部门编码',
  `leader` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '负责人',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '部门表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dept
-- ----------------------------
INSERT INTO `sys_dept` VALUES (1, 0, '总公司', 'HEAD_OFFICE', '张三', '13800138000', NULL, 1, 1, '2026-01-10 17:09:39', '2026-01-10 17:30:33');
INSERT INTO `sys_dept` VALUES (2, 1, '生产部', 'PRODUCTION_DEPT', '李四', '13800138001', NULL, 1, 1, '2026-01-10 17:09:39', '2026-01-10 17:30:33');
INSERT INTO `sys_dept` VALUES (3, 1, '质检部', 'QUALITY_DEPT', '王五', '13800138002', NULL, 2, 1, '2026-01-10 17:09:39', '2026-01-10 17:30:33');
INSERT INTO `sys_dept` VALUES (4, 1, '设备部', 'EQUIPMENT_DEPT', '赵六', '13800138003', NULL, 3, 1, '2026-01-10 17:09:39', '2026-01-10 17:30:33');
INSERT INTO `sys_dept` VALUES (5, 1, '物料部', 'MATERIAL_DEPT', '孙七', '13800138004', NULL, 4, 1, '2026-01-10 17:09:39', '2026-01-10 17:30:33');

-- ----------------------------
-- Table structure for sys_dict
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典ID',
  `dict_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典类型',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典标签',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典值',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_dict_type`(`dict_type` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '字典数据表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict
-- ----------------------------
INSERT INTO `sys_dict` VALUES (15, 'order_status', '待生产', 'PENDING', 1, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (16, 'order_status', '生产中', 'PRODUCING', 2, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (17, 'order_status', '已完成', 'COMPLETED', 3, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (18, 'order_status', '已取消', 'CANCELLED', 4, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (19, 'equipment_status', '正常', 'NORMAL', 1, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (20, 'equipment_status', '维护中', 'MAINTENANCE', 2, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (21, 'equipment_status', '故障', 'FAULT', 3, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (22, 'equipment_status', '报废', 'SCRAP', 4, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (23, 'material_type', '原材料', 'RAW', 1, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (24, 'material_type', '半成品', 'SEMI', 2, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (25, 'material_type', '成品', 'FINISHED', 3, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (26, 'material_type', '辅料', 'AUXILIARY', 4, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (27, 'material_type', '紧固件', 'FASTENER', 5, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');
INSERT INTO `sys_dict` VALUES (28, 'material_type', '零部件', 'COMPONENT', 6, 1, '2026-01-10 17:27:10', '2026-01-10 17:27:10');

-- ----------------------------
-- Table structure for sys_dict_data
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '????ID',
  `dict_type_id` bigint NULL DEFAULT NULL COMMENT '????ID',
  `dict_label` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `dict_value` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '????',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `sort` int NULL DEFAULT 0 COMMENT '??',
  `css_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '????',
  `list_class` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '??????',
  `is_default` tinyint NULL DEFAULT 0 COMMENT '?????1-??0-?',
  `status` tinyint NULL DEFAULT 1 COMMENT '???1-???0-??',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '????',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '????',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_dict_type_id`(`dict_type_id` ASC) USING BTREE,
  INDEX `idx_dict_type`(`dict_type` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '?????' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_data
-- ----------------------------
INSERT INTO `sys_dict_data` VALUES (1, 1, '正常', '1', 'user_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (2, 1, '禁用', '0', 'user_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (3, 2, '正常', '1', 'role_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (4, 2, '禁用', '0', 'role_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (5, 3, '正常', '1', 'menu_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (6, 3, '禁用', '0', 'menu_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (7, 4, '正常', '1', 'dept_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (8, 4, '禁用', '0', 'dept_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (9, 5, '正常', '1', 'post_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (10, 5, '禁用', '0', 'post_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (11, 6, '正常', '1', 'dict_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (12, 6, '禁用', '0', 'dict_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (13, 7, '待生产', '0', 'order_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (14, 7, '生产中', '1', 'order_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (15, 7, '已完成', '2', 'order_status', 3, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (16, 7, '已取消', '3', 'order_status', 4, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (17, 8, '正常', '1', 'equipment_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (18, 8, '维修中', '2', 'equipment_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (19, 8, '报废', '3', 'equipment_status', 3, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (20, 9, '合格', '1', 'quality_status', 1, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (21, 9, '不合格', '2', 'quality_status', 2, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');
INSERT INTO `sys_dict_data` VALUES (22, 9, '待检验', '0', 'quality_status', 3, NULL, NULL, 0, 1, '2026-01-10 19:09:34', '2026-01-10 19:09:34');

-- ----------------------------
-- Table structure for sys_dict_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_dict_type`;
CREATE TABLE `sys_dict_type`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '字典ID',
  `dict_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典名称',
  `dict_type` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '字典类型',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-启用，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_dict_type`(`dict_type` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '字典类型表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_dict_type
-- ----------------------------
INSERT INTO `sys_dict_type` VALUES (1, '用户状态', 'user_status', '用户状态：1-正常，0-禁用', 1, '2026-01-10 18:20:15', '2026-01-10 18:20:15');
INSERT INTO `sys_dict_type` VALUES (2, '角色状态', 'role_status', '角色状态：1-正常，0-禁用', 1, '2026-01-10 18:20:17', '2026-01-10 18:20:17');
INSERT INTO `sys_dict_type` VALUES (3, '菜单状态', 'menu_status', '菜单状态：1-正常，0-禁用', 1, '2026-01-10 18:20:20', '2026-01-10 18:20:20');
INSERT INTO `sys_dict_type` VALUES (4, '部门状态', 'dept_status', '部门状态：1-正常，0-禁用', 1, '2026-01-10 18:20:23', '2026-01-10 18:20:23');
INSERT INTO `sys_dict_type` VALUES (5, '岗位状态', 'post_status', '岗位状态：1-正常，0-禁用', 1, '2026-01-10 18:20:28', '2026-01-10 18:20:28');
INSERT INTO `sys_dict_type` VALUES (6, '字典状态', 'dict_status', '字典状态：1-正常，0-禁用', 1, '2026-01-10 18:20:31', '2026-01-10 18:20:31');
INSERT INTO `sys_dict_type` VALUES (7, '订单状态', 'order_status', '订单状态：待生产、生产中、已完成、已取消', 1, '2026-01-10 18:20:33', '2026-01-10 18:20:33');
INSERT INTO `sys_dict_type` VALUES (8, '设备状态', 'equipment_status', '设备状态：正常、维修中、报废', 1, '2026-01-10 18:21:35', '2026-01-10 18:21:35');
INSERT INTO `sys_dict_type` VALUES (9, '质量状态', 'quality_status', '质量状态：合格、不合格、待检验', 1, '2026-01-10 18:22:06', '2026-01-10 18:22:06');

-- ----------------------------
-- Table structure for sys_login_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_login_log`;
CREATE TABLE `sys_login_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `login_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录IP',
  `login_location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作系统',
  `status` tinyint NULL DEFAULT 1 COMMENT '登录状态：1-成功，0-失败',
  `msg` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '提示消息',
  `login_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '登录时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_username`(`username` ASC) USING BTREE,
  INDEX `idx_login_time`(`login_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '登录日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_login_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '菜单ID',
  `parent_id` bigint NULL DEFAULT 0 COMMENT '父菜单ID',
  `menu_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '菜单名称',
  `menu_type` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT 'menu' COMMENT '菜单类型：menu-菜单，button-按钮',
  `menu_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单编码',
  `path` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单路径',
  `component` varchar(200) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '组件路径',
  `icon` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '菜单图标',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 49 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '菜单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, 0, '首页', 'menu', 'home', '/home', 'views/Home.vue', 'Odometer', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (2, 0, '系统管理', 'menu', 'system', '/system', NULL, 'Setting', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (3, 2, '用户管理', 'menu', 'user', '/system/user', 'views/system/User.vue', 'User', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (4, 2, '角色管理', 'menu', 'role', '/system/role', 'views/system/Role.vue', 'UserFilled', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (5, 2, '菜单管理', 'menu', 'menu', '/system/menu', 'views/system/Menu.vue', 'Menu', 3, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (6, 2, '部门管理', 'menu', 'dept', '/system/dept', 'views/system/Dept.vue', 'OfficeBuilding', 4, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (7, 0, '生产管理', 'menu', 'production', '/production', NULL, 'Operation', 3, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (8, 7, '订单管理', 'menu', 'production-order', '/production/order', 'views/production/Order.vue', 'Document', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (9, 7, '工艺管理', 'menu', 'production-process', '/production/process', 'views/production/Process.vue', 'Operation', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (10, 7, '生产记录', 'menu', 'production-record', '/production/record', 'views/production/Record.vue', 'Notebook', 3, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (11, 0, '设备管理', 'menu', 'equipment', '/equipment', NULL, 'Monitor', 4, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (12, 11, '设备列表', 'menu', 'equipment-list', '/equipment/list', 'views/equipment/List.vue', 'Monitor', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (13, 11, '设备维护', 'menu', 'equipment-maintenance', '/equipment/maintenance', 'views/equipment/Maintenance.vue', 'Tools', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (14, 0, '物料管理', 'menu', 'material', '/material', NULL, 'Box', 5, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (15, 14, '物料列表', 'menu', 'material-list', '/material/list', 'views/material/List.vue', 'Box', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (16, 14, '库存管理', 'menu', 'material-inventory', '/material/inventory', 'views/material/Inventory.vue', 'Goods', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (17, 0, '质量管理', 'menu', 'quality', '/quality', NULL, 'DocumentChecked', 6, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (18, 17, '质量检验', 'menu', 'quality-inspection', '/quality/inspection', 'views/quality/Inspection.vue', 'DocumentChecked', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (19, 17, '质量追溯', 'menu', 'quality-trace', '/quality/trace', 'views/quality/Trace.vue', 'Connection', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (20, 0, '报表管理', 'menu', 'report', '/report', NULL, 'DataAnalysis', 7, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (21, 20, '生产报表', 'menu', 'report-production', '/report/production', 'views/report/Production.vue', 'TrendCharts', 1, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (22, 20, '设备报表', 'menu', 'report-equipment', '/report/equipment', 'views/report/Equipment.vue', 'PieChart', 2, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');
INSERT INTO `sys_menu` VALUES (23, 20, '质量报表', 'menu', 'report-quality', '/report/quality', 'views/report/Quality.vue', 'DataLine', 3, 1, '2026-01-10 17:44:06', '2026-01-10 17:44:06');

-- ----------------------------
-- Table structure for sys_online_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_online_user`;
CREATE TABLE `sys_online_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NULL DEFAULT NULL COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `token` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '令牌',
  `login_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录IP',
  `login_location` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '登录地点',
  `browser` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '浏览器类型',
  `os` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作系统',
  `login_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '登录时间',
  `expire_time` datetime NULL DEFAULT NULL COMMENT '过期时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_token`(`token` ASC) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_expire_time`(`expire_time` ASC) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '在线用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_online_user
-- ----------------------------

-- ----------------------------
-- Table structure for sys_oper_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_oper_log`;
CREATE TABLE `sys_oper_log`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `module` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '模块标题',
  `business_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '业务类型',
  `method` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '方法名称',
  `request_method` varchar(10) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求方式',
  `oper_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '操作人员',
  `oper_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '请求URL',
  `oper_ip` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '主机地址',
  `oper_param` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '请求参数',
  `json_result` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '返回参数',
  `status` tinyint NULL DEFAULT 1 COMMENT '操作状态：1-成功，0-失败',
  `error_msg` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '错误消息',
  `oper_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '操作日志表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_oper_log
-- ----------------------------

-- ----------------------------
-- Table structure for sys_post
-- ----------------------------
DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '岗位ID',
  `post_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '岗位名称',
  `post_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '岗位编码',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-启用，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_post_code`(`post_code` ASC) USING BTREE,
  INDEX `idx_status`(`status` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 24 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '岗位信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_post
-- ----------------------------
INSERT INTO `sys_post` VALUES (1, '总经理', 'GM', '公司总经理', 1, 1, '2026-01-10 18:22:43', '2026-01-10 18:22:43');
INSERT INTO `sys_post` VALUES (2, '生产经理', 'PM', '生产部门经理', 2, 1, '2026-01-10 18:22:50', '2026-01-10 18:22:50');
INSERT INTO `sys_post` VALUES (3, '设备经理', 'EM', '设备部门经理', 3, 1, '2026-01-10 18:23:00', '2026-01-10 18:23:00');
INSERT INTO `sys_post` VALUES (4, '质量经理', 'QM', '质量部门经理', 4, 1, '2026-01-10 18:23:37', '2026-01-10 18:23:37');
INSERT INTO `sys_post` VALUES (5, '物料经理', 'MM', '物料部门经理', 5, 1, '2026-01-10 18:23:42', '2026-01-10 18:23:42');
INSERT INTO `sys_post` VALUES (6, '生产主管', 'PS', '生产部门主管', 6, 1, '2026-01-10 18:23:47', '2026-01-10 18:23:47');
INSERT INTO `sys_post` VALUES (7, '设备主管', 'ES', '设备部门主管', 7, 1, '2026-01-10 18:23:58', '2026-01-10 18:23:58');
INSERT INTO `sys_post` VALUES (8, '质量主管', 'QS', '质量部门主管', 8, 1, '2026-01-10 18:24:09', '2026-01-10 18:24:09');
INSERT INTO `sys_post` VALUES (9, '物料主管', 'MS', '物料部门主管', 9, 1, '2026-01-10 18:24:32', '2026-01-10 18:24:32');
INSERT INTO `sys_post` VALUES (10, '操作员', 'OP', '生产线操作员', 10, 1, '2026-01-10 18:24:46', '2026-01-10 18:24:46');
INSERT INTO `sys_post` VALUES (11, '检验员', 'QC', '质量检验员', 11, 1, '2026-01-10 18:24:58', '2026-01-10 18:24:58');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '角色ID',
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色名称',
  `role_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '角色编码',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '描述',
  `sort` int NULL DEFAULT 0 COMMENT '排序',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_role_code`(`role_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'ROLE_ADMIN', '拥有系统所有权限', 1, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);
INSERT INTO `sys_role` VALUES (2, '普通用户', 'ROLE_USER', '拥有基本操作权限', 2, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);
INSERT INTO `sys_role` VALUES (3, '管理员', 'ADMIN', '系统管理员', 3, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);
INSERT INTO `sys_role` VALUES (4, '用户', 'USER', '普通用户', 4, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);
INSERT INTO `sys_role` VALUES (5, '生产人员', 'PRODUCTION', '生产部门人员', 5, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);
INSERT INTO `sys_role` VALUES (6, '设备人员', 'EQUIPMENT', '设备管理部门人员', 6, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);
INSERT INTO `sys_role` VALUES (7, '质检人员', 'QUALITY', '质量检验部门人员', 7, 1, '2026-01-10 17:42:34', '2026-01-10 17:42:34', NULL, NULL);

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `menu_id` bigint NOT NULL COMMENT '菜单ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_role_id`(`role_id` ASC) USING BTREE,
  INDEX `idx_menu_id`(`menu_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 175 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '角色菜单关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (130, 1, 1, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (131, 1, 2, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (132, 1, 3, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (133, 1, 4, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (134, 1, 5, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (135, 1, 6, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (136, 1, 7, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (137, 1, 8, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (138, 1, 9, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (139, 1, 10, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (140, 1, 11, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (141, 1, 12, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (142, 1, 13, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (143, 1, 14, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (144, 1, 15, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (145, 1, 16, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (146, 1, 17, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (147, 1, 18, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (148, 1, 19, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (149, 1, 20, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (150, 1, 21, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (151, 1, 22, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (152, 1, 23, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (153, 2, 7, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (154, 2, 8, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (155, 2, 9, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (156, 2, 10, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (157, 5, 7, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (158, 5, 8, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (159, 5, 9, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (160, 5, 10, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (161, 5, 11, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (162, 5, 12, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (163, 5, 13, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (164, 5, 14, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (165, 5, 15, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (166, 6, 7, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (167, 6, 11, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (168, 6, 12, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (169, 6, 13, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (170, 6, 14, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (171, 7, 7, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (172, 7, 17, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (173, 7, 18, '2026-01-10 17:45:04');
INSERT INTO `sys_role_menu` VALUES (174, 7, 19, '2026-01-10 17:45:04');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '手机号',
  `dept_id` bigint NULL DEFAULT NULL COMMENT '部门ID',
  `post_id` bigint NULL DEFAULT NULL COMMENT '岗位ID',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态：1-正常，0-禁用',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `create_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '创建人',
  `update_by` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '更新人',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '123456', '管理员', 'admin@mes.com', '13800138000', NULL, NULL, 1, '2026-01-10 17:09:39', '2026-01-10 20:48:27', NULL, NULL);
INSERT INTO `sys_user` VALUES (2, 'zhangsan', '123456', '张三', 'zhangsan@mes.com', '13900139001', 2, NULL, 1, '2026-01-10 17:42:34', '2026-01-10 19:01:07', NULL, NULL);
INSERT INTO `sys_user` VALUES (3, 'lisi', '123456', '李四', 'lisi@mes.com', '13900139002', 3, NULL, 1, '2026-01-10 17:42:34', '2026-01-10 19:01:10', NULL, NULL);
INSERT INTO `sys_user` VALUES (4, 'wangwu', '123456', '王五', 'wangwu@mes.com', '13900139003', 4, NULL, 1, '2026-01-10 17:42:34', '2026-01-10 19:01:12', NULL, NULL);
INSERT INTO `sys_user` VALUES (5, 'zhaoliu', '123456', '赵六', 'zhaoliu@mes.com', '13900139004', 5, NULL, 1, '2026-01-10 17:42:34', '2026-01-10 19:01:16', NULL, NULL);

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '关联ID',
  `user_id` bigint NOT NULL COMMENT '用户ID',
  `role_id` bigint NOT NULL COMMENT '角色ID',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_user_id`(`user_id` ASC) USING BTREE,
  INDEX `idx_role_id`(`role_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户角色关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (7, 1, 1, '2026-01-10 17:42:34');
INSERT INTO `sys_user_role` VALUES (8, 2, 2, '2026-01-10 17:42:34');
INSERT INTO `sys_user_role` VALUES (9, 3, 5, '2026-01-10 17:42:34');
INSERT INTO `sys_user_role` VALUES (10, 4, 6, '2026-01-10 17:42:34');
INSERT INTO `sys_user_role` VALUES (11, 5, 7, '2026-01-10 17:42:34');

SET FOREIGN_KEY_CHECKS = 1;
