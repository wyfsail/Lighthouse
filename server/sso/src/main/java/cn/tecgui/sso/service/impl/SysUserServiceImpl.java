package cn.tecgui.sso.service.impl;

import cn.tecgui.sso.domain.SysUser;
import cn.tecgui.sso.mapper.SysUserMapper;
import cn.tecgui.sso.service.SysUserService;
import cn.tecgui.sso.utils.SecureUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser>
    implements SysUserService{

    private final SysUserMapper sysUserMapper;

    public SysUserServiceImpl(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;
    }

    @Override
    public SysUser selectUserByUsername(String username) {

        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        return sysUserMapper.selectOne(queryWrapper);
    }

    @Override
    public boolean insertUser(SysUser sysUser) {
        sysUser.setPassword(SecureUtils.encryptStrPassword(sysUser.getPassword()));
        return sysUserMapper.insert(sysUser)>0;
    }

    @Override
    public SysUser selectUserByUserUid(long loginIdAsLong) {
        return sysUserMapper.selectById(loginIdAsLong);
    }
}




