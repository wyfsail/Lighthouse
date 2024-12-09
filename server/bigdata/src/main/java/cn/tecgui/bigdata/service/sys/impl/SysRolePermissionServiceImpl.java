package cn.tecgui.bigdata.service.sys.impl;

import cn.tecgui.bigdata.domain.sys.SysRolePermission;
import cn.tecgui.bigdata.mapper.sys.SysRolePermissionMapper;
import cn.tecgui.bigdata.service.sys.SysRolePermissionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【sys_role_permission(角色权限表)】的数据库操作Service实现
 * @createDate 2024-11-13 14:11:43
 */
@Service
public class SysRolePermissionServiceImpl extends ServiceImpl<SysRolePermissionMapper, SysRolePermission>
        implements SysRolePermissionService {

    private final SysRolePermissionMapper sysRolePermissionMapper;

    public SysRolePermissionServiceImpl(SysRolePermissionMapper sysRolePermissionMapper) {
        this.sysRolePermissionMapper = sysRolePermissionMapper;
    }

    @Override
    public void updateListByRoleId(String role, List<String> permissions) {
        sysRolePermissionMapper.deleteByRole(role);
        sysRolePermissionMapper.updateListByRoleId(role, permissions);
    }
}




