package cn.tecgui.sso.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import cn.tecgui.sso.domain.SocialUser;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface SocialUserMapper extends BaseMapper<SocialUser> {
    SocialUser selectExit(@Param("source") String source,@Param("uuid") String uuid);

    SocialUser selectBind(@Param("source") String source,@Param("uuid") String uuid);
    // 如果有自定义查询，可以在这里添加方法
}
