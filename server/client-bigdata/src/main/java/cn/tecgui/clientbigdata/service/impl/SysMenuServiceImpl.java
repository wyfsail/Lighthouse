package cn.tecgui.clientbigdata.service.impl;

import cn.tecgui.clientbigdata.domain.SysMenu;
import cn.tecgui.clientbigdata.mapper.SysMenuMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.tecgui.clientbigdata.service.SysMenuService;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
* @author LL318
* @description 针对表【sys_menu(目录表)】的数据库操作Service实现
*/
@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu>
    implements SysMenuService{

    private final SysMenuMapper sysMenuMapper;

    public SysMenuServiceImpl(SysMenuMapper sysMenuMapper) {
        this.sysMenuMapper = sysMenuMapper;
    }

    /**
     * 根据用户ID查询菜单列表。
     * @param uid 用户的唯一标识符。
     */
    @Override
    public List<SysMenu> selectMenuListByUserId(Long uid) {
        return sysMenuMapper.selectMenuListByUserId(uid);
    }
}




