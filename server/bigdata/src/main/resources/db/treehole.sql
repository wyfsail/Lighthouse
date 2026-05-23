-- 树洞帖子表
CREATE TABLE IF NOT EXISTS `app_tree_hole` (
  `id` bigint(20) NOT NULL COMMENT '主键ID',
  `content` text COMMENT '内容',
  `type` varchar(50) DEFAULT NULL COMMENT '类型',
  `likes` int(11) DEFAULT '0' COMMENT '点赞数',
  `reply_count` int(11) DEFAULT '0' COMMENT '回复数',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `deleted` int(11) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='树洞帖子表';

-- 树洞回复表
CREATE TABLE IF NOT EXISTS `app_tree_hole_reply` (
  `id` bigint(20) NOT NULL COMMENT '主键ID',
  `post_id` bigint(20) NOT NULL COMMENT '帖子ID',
  `replier` varchar(100) DEFAULT NULL COMMENT '回复者名称',
  `content` text COMMENT '回复内容',
  `is_ai` int(11) DEFAULT '0' COMMENT '是否AI回复 (1: 是, 0: 否)',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `deleted` int(11) DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  KEY `idx_post_id` (`post_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='树洞回复表';
