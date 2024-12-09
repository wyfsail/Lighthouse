package cn.tecgui.sso.service;

import cn.tecgui.sso.domain.SysRoutes;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【sys_routes】的数据库操作Service
 * @createDate 2024-10-17 00:12:41
 */
public interface SysRoutesService extends IService<SysRoutes> {

    List<SysRoutes> getAllRoutesList();
}
