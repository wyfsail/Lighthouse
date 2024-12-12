package cn.tecgui.sso.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.tecgui.sso.mapper.SocialUserMapper;
import cn.tecgui.sso.domain.SocialUser;
import cn.tecgui.sso.service.ISocialUserService;
import org.springframework.stereotype.Service;

@Service
public class SocialUserServiceImpl extends ServiceImpl<SocialUserMapper, SocialUser> implements ISocialUserService {
    // 可以实现业务逻辑方法
}