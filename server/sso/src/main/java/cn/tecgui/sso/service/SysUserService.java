package cn.tecgui.sso.service;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.sso.domain.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author LL318
 * @description 针对表【sys_user】的数据库操作Service
 * @createDate 2024-10-16 21:51:51
 */
public interface SysUserService extends IService<SysUser> {
    SysUser selectUserByUsername(String username);

    SaResult insertUser(SysUser sysUser,long uid);

    SysUser selectUserByUserUid(long loginIdAsLong);

    SaResult updateUserInfo(SysUser user);

    int updateUserAvatar(long loginIdAsLong, String urlImg);

    SysUser selectExitOauth(String source, String uuid);
}
