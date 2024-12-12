package cn.tecgui.sso.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.tecgui.sso.domain.SocialUserAuth;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SocialUserAuthMapper extends BaseMapper<SocialUserAuth> {

}