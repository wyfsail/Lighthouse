package cn.tecgui.bigdata.service.sys;

import cn.tecgui.bigdata.domain.sys.SysRolePermission;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【sys_role_permission(角色权限表)】的数据库操作Service
 * @createDate 2024-11-13 14:11:43
 */
public interface SysRolePermissionService extends IService<SysRolePermission> {

    void updateListByRoleId(String role, List<String> permissions);
}
