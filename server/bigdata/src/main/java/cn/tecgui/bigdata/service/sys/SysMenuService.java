package cn.tecgui.bigdata.service.sys;

import cn.tecgui.bigdata.domain.sys.SysMenu;
import cn.tecgui.bigdata.entity.vo.sys.SysMenuVO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【sys_menu(目录表)】的数据库操作Service
 * @createDate 2024-10-28 20:00:42
 */
public interface SysMenuService extends IService<SysMenu> {

    List<SysMenuVO> selectMenuListByUserId(Long uid);
}
