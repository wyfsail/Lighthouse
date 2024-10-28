package cn.tecgui.clientbigdata.mapper;

import cn.tecgui.clientbigdata.domain.RolePermission;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author LL318
* @description 针对表【role_permission(角色权限表)】的数据库操作Mapper
* @createDate 2024-10-28 20:00:42
* @Entity cn.tecgui.clientbigdata.domain.RolePermission
*/
@Mapper
public interface RolePermissionMapper extends BaseMapper<RolePermission> {

}




