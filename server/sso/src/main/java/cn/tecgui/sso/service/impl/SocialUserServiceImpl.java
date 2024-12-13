package cn.tecgui.sso.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.tecgui.sso.mapper.SocialUserMapper;
import cn.tecgui.sso.domain.SocialUser;
import cn.tecgui.sso.service.ISocialUserService;
import org.springframework.stereotype.Service;

@Service
public class SocialUserServiceImpl extends ServiceImpl<SocialUserMapper, SocialUser> implements ISocialUserService {

    private final SocialUserMapper socialUserMapper;

    public SocialUserServiceImpl(SocialUserMapper socialUserMapper) {
        this.socialUserMapper = socialUserMapper;
    }

    @Override
    public SocialUser selectExit(String source, String uuid) {
        return socialUserMapper.selectExit(source,uuid);
    }

    @Override
    public SocialUser selectBind(String source, String uuid) {
        return socialUserMapper.selectBind(source,uuid);
    }
}