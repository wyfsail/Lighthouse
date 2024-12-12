package cn.tecgui.sso.service;

import com.baomidou.mybatisplus.extension.service.IService;
import cn.tecgui.sso.domain.SocialUser;

public interface ISocialUserService extends IService<SocialUser> {
    SocialUser selectExit(String source, String uuid);

    SocialUser selectBind(String source, String uuid);
}