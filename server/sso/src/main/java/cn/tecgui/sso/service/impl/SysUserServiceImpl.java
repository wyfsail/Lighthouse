package cn.tecgui.sso.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.lang.Snowflake;
import cn.tecgui.sso.domain.AuthUserRole;
import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.mapper.AuthUserRoleMapper;
import cn.tecgui.sso.mapper.SysUserMapper;
import cn.tecgui.sso.service.SysUserService;
import cn.tecgui.sso.utils.SecureUtils;
import cn.tecgui.sso.utils.date.TimeMap;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
        implements SysUserService {

    private final AuthUserRoleMapper authUserRoleMapper;
    private final SysUserMapper sysUserMapper;

    public SysUserServiceImpl(AuthUserRoleMapper authUserRoleMapper, SysUserMapper sysUserMapper) {
        this.authUserRoleMapper = authUserRoleMapper;
        this.sysUserMapper = sysUserMapper;
    }

    @Override
    public SysUser selectUserByUsername(String username) {

        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return sysUserMapper.selectOne(queryWrapper);
    }

    @Override
    public SaResult insertUser(SysUser sysUser) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", sysUser.getUsername());
        SysUser temp = sysUserMapper.selectOne(queryWrapper);
        if (temp != null) {
            return SaResult.error("用户名已存在");
        } else {
            Snowflake snowflake = new Snowflake();
            Long uid = snowflake.nextId();
            sysUser.setUid(uid);
            sysUser.setInsertTime(TimeMap.formatTime());
            sysUser.setPassword(SecureUtils.encryptStrPassword(sysUser.getPassword()));
            AuthUserRole authUserRole = new AuthUserRole(uid, "user");
            authUserRoleMapper.insert(authUserRole);
            int r = sysUserMapper.insert(sysUser);
            if (r > 0) {
                return SaResult.ok("注册成功");
            } else {
                return SaResult.error("注册失败");
            }
        }
    }

    @Override
    public SysUser selectUserByUserUid(long loginIdAsLong) {
        return sysUserMapper.selectById(loginIdAsLong);
    }

    @Override
    public SaResult updateUserInfo(SysUser user) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("uid", StpUtil.getLoginIdAsLong());
        SysUser temp = sysUserMapper.selectOne(queryWrapper);
        user.setUid(temp.getUid());
        user.setUpdateTime(TimeMap.formatTime());
        user.setInsertTime(temp.getInsertTime());
        user.setPassword(temp.getPassword());
        user.setAvatar(temp.getAvatar());
        int r = sysUserMapper.updateById(user);
        if (r > 0) {
            return SaResult.ok("修改成功");
        } else {
            return SaResult.error("修改失败");
        }
    }

    @Override
    public int updateUserAvatar(long uid, String url) {
        return sysUserMapper.updateAvatar(uid, url);
    }

    @Override
    public SysUser selectExitOauth(String source, String uuid) {
        return sysUserMapper.selectExitOauth(source,uuid);
    }
}




