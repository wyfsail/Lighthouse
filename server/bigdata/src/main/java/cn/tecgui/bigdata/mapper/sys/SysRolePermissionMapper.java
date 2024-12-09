package cn.tecgui.bigdata.mapper.sys;

import cn.tecgui.bigdata.domain.sys.SysRolePermission;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【sys_role_permission(角色权限表)】的数据库操作Mapper
 * @createDate 2024-11-13 14:11:43
 * @Entity cn.tecgui.bigdata.domain.sys.SysRolePermission
 */
@Mapper
public interface SysRolePermissionMapper extends BaseMapper<SysRolePermission> {

    void deleteByRole(String role);

    void updateListByRoleId(@Param("role") String role, @Param("permissions") List<String> permissions);
}




