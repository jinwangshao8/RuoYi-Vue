-- -----------------------------
-- PDF管理表
-- -----------------------------
DROP TABLE IF EXISTS `sys_pdf`;
CREATE TABLE `sys_pdf` (
  `pdf_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'PDF主键',
  `pdf_title` varchar(255) NOT NULL COMMENT 'PDF标题',
  `pdf_description` text COMMENT 'PDF描述',
  `pdf_file_name` varchar(255) NOT NULL COMMENT 'PDF文件名',
  `pdf_file_path` varchar(500) NOT NULL COMMENT 'PDF文件路径',
  `pdf_file_size` bigint(20) DEFAULT NULL COMMENT 'PDF文件大小(字节)',
  `total_pages` int(11) DEFAULT NULL COMMENT '总页数',
  `status` char(1) NOT NULL DEFAULT '0' COMMENT '状态(0:待处理,1:处理中,2:处理完成,3:处理失败)',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志(0代表存在 2代表删除)',
  PRIMARY KEY (`pdf_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='PDF管理表';

-- -----------------------------
-- PDF图片明细表
-- -----------------------------
DROP TABLE IF EXISTS `sys_pdf_image`;
CREATE TABLE `sys_pdf_image` (
  `image_id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '图片主键',
  `pdf_id` bigint(20) NOT NULL COMMENT 'PDF主键',
  `page_number` int(11) NOT NULL COMMENT '页码',
  `image_file_name` varchar(255) NOT NULL COMMENT '图片文件名',
  `image_file_path` varchar(500) NOT NULL COMMENT '图片文件路径',
  `image_file_size` bigint(20) DEFAULT NULL COMMENT '图片文件大小(字节)',
  `image_width` int(11) DEFAULT NULL COMMENT '图片宽度',
  `image_height` int(11) DEFAULT NULL COMMENT '图片高度',
  `status` char(1) NOT NULL DEFAULT '0' COMMENT '状态(0:待处理,1:处理完成,2:处理失败)',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_by` varchar(64) DEFAULT '' COMMENT '创建者',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT '' COMMENT '更新者',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `del_flag` char(1) DEFAULT '0' COMMENT '删除标志(0代表存在 2代表删除)',
  PRIMARY KEY (`image_id`),
  KEY `idx_pdf_id` (`pdf_id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COMMENT='PDF图片明细表';

-- -----------------------------
-- 菜单SQL
-- -----------------------------
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES ('PDF管理', '1000', '9', 'pdf', 'system/pdf/index', '1', '0', 'C', '0', '0', 'system:pdf:list', 'pdf', 'admin', sysdate(), '', null, 'PDF管理菜单');
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES ('查询', '1020', '1', '#', '', '1', '0', 'F', '0', '0', 'system:pdf:list', '', 'admin', sysdate(), '', null, '');
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES ('新增', '1020', '2', '#', '', '1', '0', 'F', '0', '0', 'system:pdf:add', '', 'admin', sysdate(), '', null, '');
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES ('修改', '1020', '3', '#', '', '1', '0', 'F', '0', '0', 'system:pdf:edit', '', 'admin', sysdate(), '', null, '');
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES ('删除', '1020', '4', '#', '', '1', '0', 'F', '0', '0', 'system:pdf:remove', '', 'admin', sysdate(), '', null, '');
INSERT INTO `sys_menu` (`menu_name`, `parent_id`, `order_num`, `path`, `component`, `is_frame`, `is_cache`, `menu_type`, `visible`, `status`, `perms`, `icon`, `create_by`, `create_time`, `update_by`, `update_time`, `remark`) VALUES ('导出', '1020', '5', '#', '', '1', '0', 'F', '0', '0', 'system:pdf:export', '', 'admin', sysdate(), '', null, '');
