package cn.tecgui.sso.mapper;

import cn.tecgui.sso.domain.AuthUserRole;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * @author LL318
 * @description 针对表【auth_user_role】的数据库操作Mapper
 * @createDate 2024-10-25 12:11:41
 * @Entity cn.tecgui.sso.domain.AuthUserRole
 */
@Mapper
public interface AuthUserRoleMapper extends BaseMapper<AuthUserRole> {

}




