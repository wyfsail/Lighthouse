package cn.tecgui.sso.service.impl;

import cn.dev33.satoken.util.SaResult;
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
    public SaResult insertUser(SysUser sysUser) {
        QueryWrapper<SysUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", sysUser.getUsername());
        SysUser temp=sysUserMapper.selectOne(queryWrapper);
        if(temp!=null){
            return SaResult.error("用户名已存在");
        }else{
            sysUser.setPassword(SecureUtils.encryptStrPassword(sysUser.getPassword()));
            int r=sysUserMapper.insert(sysUser);
            if(r>0){
                return SaResult.ok("注册成功");
            }else{
                return SaResult.error("注册失败");
            }
        }
    }

    @Override
    public SysUser selectUserByUserUid(long loginIdAsLong) {
        return sysUserMapper.selectById(loginIdAsLong);
    }
}




