-- ==============================================
-- 用户行为埋点数据汇总表
-- ==============================================
CREATE TABLE `sys_user_web_track` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `pv_count` bigint(20) NOT NULL DEFAULT '0' COMMENT '页面访问量',
  `click_count` bigint(20) NOT NULL DEFAULT '0' COMMENT '点击次数',
  `error_count` bigint(20) NOT NULL DEFAULT '0' COMMENT '错误事件',
  `dwell_count` bigint(20) NOT NULL DEFAULT '0' COMMENT '停留次数',
  `last_event_time` datetime DEFAULT NULL COMMENT '最后触发时间',
  `last_page_url` varchar(512) DEFAULT NULL COMMENT '最后触发页面',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `idx_uid` (`uid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户埋点数据汇总表';


