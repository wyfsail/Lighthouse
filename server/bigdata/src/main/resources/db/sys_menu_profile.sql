-- ============================================
-- 管理端用户画像菜单配置 SQL
-- ============================================

-- 1. 添加用户画像菜单项
-- 注意：请根据实际的parent_id和sort值进行调整
INSERT INTO `sys_menu` (
    `parent_id`, 
    `menu_name`, 
    `menu_type`, 
    `path`, 
    `icon`, 
    `permission`, 
    `sort`, 
    `status`, 
    `create_time`, 
    `update_time`
) VALUES (
    1,                          -- 父菜单ID（请根据实际情况调整）
    '用户画像',                 -- 菜单名称
    'menu',                     -- 菜单类型
    '/page/profile',            -- 前端路由
    'user',                     -- 图标（根据实际图标库调整）
    'sys:profile:manager',      -- 权限标识
    5,                          -- 排序（在预警管理后面）
    '1',                        -- 状态：1启用，0禁用
    NOW(),                      -- 创建时间
    NOW()                       -- 更新时间
);

-- 2. 查询刚插入的菜单ID（用于后续授权）
SELECT 
    id, 
    menu_name, 
    path, 
    permission 
FROM 
    sys_menu 
WHERE 
    permission = 'sys:profile:manager';

-- 3. 为管理员角色授予用户画像权限
-- 方式A：如果有sys_role_menu关联表
-- 注意：需要先查询管理员角色ID和菜单ID
INSERT INTO `sys_role_menu` (
    `role_id`,              -- 管理员角色ID（请根据实际情况调整）
    `menu_id`,              -- 上面插入的菜单ID
    `create_time`
) VALUES (
    1,                      -- 假设管理员角色ID为1
    LAST_INSERT_ID(),       -- 使用刚才插入的菜单ID
    NOW()
);

-- 方式B：如果权限存储在其他表，请根据实际表结构调整

-- ============================================
-- 验证SQL
-- ============================================

-- 查看所有菜单（验证是否插入成功）
SELECT 
    id,
    parent_id,
    menu_name,
    path,
    permission,
    sort,
    status
FROM 
    sys_menu
WHERE 
    menu_type = 'menu'
ORDER BY 
    sort ASC;

-- 查看用户画像菜单详情
SELECT * FROM sys_menu WHERE permission = 'sys:profile:manager';

-- ============================================
-- 回滚SQL（如果需要删除）
-- ============================================

-- 删除用户画像菜单
-- DELETE FROM sys_menu WHERE permission = 'sys:profile:manager';

-- 删除角色关联（如果有）
-- DELETE FROM sys_role_menu WHERE menu_id = (SELECT id FROM sys_menu WHERE permission = 'sys:profile:manager');

-- ============================================
-- 说明
-- ============================================

/*
菜单配置说明：

1. parent_id: 
   - 如果作为一级菜单，设置为 NULL 或 0
   - 如果作为二级菜单，设置为父菜单的ID
   - 建议与"预警管理"同级

2. sort:
   - 数字越小越靠前
   - 建议设置在预警管理(warning)之后

3. icon:
   - 根据实际使用的图标库调整
   - 常见值：user, team, usergroup-add, etc.

4. permission:
   - 格式：模块:功能:操作
   - 本例：sys:profile:manager
   - 用于前端路由权限校验

5. 角色授权：
   - 需要根据实际的权限管理表结构进行调整
   - 如果使用的是自动授权，可能不需要手动插入sys_role_menu
*/


