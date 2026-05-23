-- =====================================================
-- 完整修复：所有菜单权限 + 预警管理图标
-- =====================================================

-- 步骤1: 查看当前菜单配置
SELECT '========== 1. 当前所有菜单配置 ==========' AS '';
SELECT id, name, type, url, permission, icon, parent, deleted
FROM sys_menu
WHERE deleted = 0
ORDER BY parent, id;

-- 步骤2: 更新预警管理的图标
UPDATE sys_menu 
SET icon = 'compass' 
WHERE permission = 'sys:warning:manager' OR name = '预警管理';

-- 验证更新
SELECT '========== 2. 预警管理图标更新结果 ==========' AS '';
SELECT id, name, icon, permission 
FROM sys_menu 
WHERE permission = 'sys:warning:manager' OR name = '预警管理';

-- 步骤3: 为所有一级菜单和子菜单添加管理员权限
-- 删除旧的权限记录（可选，如果需要重置）
-- DELETE FROM sys_role_permission WHERE role_id IN (1, 2);

-- 为role_id=1和role_id=2批量添加所有菜单权限
INSERT IGNORE INTO sys_role_permission (role_id, permission, create_time)
SELECT 1, permission, NOW()
FROM sys_menu
WHERE deleted = 0 
  AND permission IS NOT NULL 
  AND permission != '';

INSERT IGNORE INTO sys_role_permission (role_id, permission, create_time)
SELECT 2, permission, NOW()
FROM sys_menu
WHERE deleted = 0 
  AND permission IS NOT NULL 
  AND permission != '';

-- 步骤4: 验证所有权限配置
SELECT '========== 3. role_id=2 的所有权限（应包含所有菜单）==========' AS '';
SELECT rp.role_id, rp.permission, m.name as menu_name, m.icon, m.url
FROM sys_role_permission rp
LEFT JOIN sys_menu m ON rp.permission = m.permission
WHERE rp.role_id = 2
ORDER BY rp.permission;

-- 步骤5: 检查哪些菜单还缺少权限
SELECT '========== 4. 检查：还有哪些菜单没有权限配置 ==========' AS '';
SELECT m.id, m.name, m.permission, m.url, m.icon
FROM sys_menu m
WHERE m.deleted = 0 
  AND m.permission IS NOT NULL 
  AND m.permission != ''
  AND m.permission NOT IN (
    SELECT permission 
    FROM sys_role_permission 
    WHERE role_id = 2
  );

-- 步骤6: 最终验证 - 模拟后端查询
SELECT '========== 5. 最终验证：role_id=2能看到的所有菜单 ==========' AS '';
SELECT m.id, m.name, m.type, m.url, m.permission, m.icon, m.parent
FROM sys_menu AS m
WHERE m.deleted = 0
  AND m.permission IN (
    SELECT permission
    FROM sys_role_permission
    WHERE role_id = 2
  )
ORDER BY m.parent, m.id;


