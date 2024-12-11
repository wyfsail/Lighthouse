package cn.tecgui.sso.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.tecgui.sso.mapper.SocialUserAuthMapper;
import cn.tecgui.sso.domain.SocialUserAuth;
import cn.tecgui.sso.service.ISocialUserAuthService;
import org.springframework.stereotype.Service;

@Service
public class SocialUserAuthServiceImpl extends ServiceImpl<SocialUserAuthMapper, SocialUserAuth> implements ISocialUserAuthService {
}