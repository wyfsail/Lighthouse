package cn.tecgui.sso.mapper;

import cn.tecgui.sso.domain.SysUser;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author LL318
 * @description 针对表【sys_user】的数据库操作Mapper
 * @createDate 2024-10-16 21:51:51
 * @Entity cn.tecgui.sso.domain.SysUser
 */
@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {

    int updateAvatar(@Param("uid") long uid, @Param("url") String url);

    SysUser selectExitOauth(@Param("source") String source,@Param("uuid") String uuid);
}




