package cn.tecgui.sso.config;

import cn.dev33.satoken.stp.StpInterface;
import cn.tecgui.sso.domain.AuthUserRole;
import cn.tecgui.sso.mapper.AuthUserRoleMapper;
import cn.tecgui.sso.service.AuthUserRoleService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 自定义权限加载接口实现类
 */
@Component
public class RoleConfig implements StpInterface {
    private final AuthUserRoleService authUserRoleService;

    public RoleConfig(AuthUserRoleService authUserRoleService) {
        this.authUserRoleService = authUserRoleService;
    }

    @Override
    public List<String> getPermissionList(Object o, String s) {
        return Collections.emptyList();
    }

    /**
     * 返回一个账号所拥有的角色标识集合 (权限与角色可分开校验)
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        List<String> list = new ArrayList<>();
        QueryWrapper<AuthUserRole> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", loginId);
        List<AuthUserRole> authUserRoles=authUserRoleService.list(queryWrapper);
        for (AuthUserRole authUserRole : authUserRoles) {
            list.add(authUserRole.getRole());
        }
        return list;
    }

}

