CREATE TABLE `app_game_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `uid` bigint(20) NOT NULL COMMENT '用户ID',
  `game_name` varchar(50) NOT NULL COMMENT '游戏名称',
  `score` int(11) NOT NULL COMMENT '得分',
  `detail` varchar(500) DEFAULT NULL COMMENT '详情(如关键词)',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='游戏记录表';
