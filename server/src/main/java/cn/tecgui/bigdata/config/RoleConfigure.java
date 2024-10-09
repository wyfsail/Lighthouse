package cn.tecgui.bigdata.config;

import cn.dev33.satoken.stp.StpInterface;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * @date 2024-10-9
 * @description 自定义权限加载接口实现类
 * @author lulin
 */
@Component
public class RoleConfigure implements StpInterface {

    /**
     * @date 2024-10-9
     * @description 返回账号所拥有的权限集合
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        return new ArrayList<String>();
    }

    /**
     * @date 2024-10-9
     * @description 返回账号所拥有的角色标识集合
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        return new ArrayList<String>();
    }
}

