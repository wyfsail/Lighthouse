package cn.tecgui.clientbigdata.mapper;

import cn.tecgui.clientbigdata.domain.SysMenu;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author LL318
* @description 针对表【sys_menu(目录表)】的数据库操作Mapper
* @createDate 2024-10-28 20:00:42
* @Entity cn.tecgui.clientbigdata.domain.SysMenu
*/
@Mapper
public interface SysMenuMapper extends BaseMapper<SysMenu> {

    List<SysMenu> selectMenuListByUserId(Long uid);
}




