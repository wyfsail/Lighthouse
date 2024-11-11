package cn.tecgui.bigdata.service.impl;

import cn.tecgui.bigdata.domain.SysMenu;
import cn.tecgui.bigdata.entity.vo.SysMenuVO;
import cn.tecgui.bigdata.mapper.SysMenuMapper;
import cn.tecgui.bigdata.service.SysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    public List<SysMenuVO> selectMenuListByUserId(Long uid) {
        List<SysMenu> sysMenus = sysMenuMapper.selectMenuListByUserId(uid);
        List<SysMenuVO> sysMenuVOList=new ArrayList<>();
        for (SysMenu sysMenu : sysMenus) {
            if(sysMenu.getParent()==0){
                sysMenuVOList.add(new SysMenuVO(sysMenu));
            }else{
                for (SysMenuVO sysMenuVO : sysMenuVOList) {
                    System.out.println("parent:"+sysMenuVO.getParent());
                    System.out.println("children:"+sysMenuVO.getId());
                    if (Objects.equals(sysMenuVO.getId(), sysMenu.getParent())) {
                        sysMenuVO.putChildren(new SysMenuVO(sysMenu));
                    }
                }
            }
        }
        System.out.println(sysMenuVOList);
        return sysMenuVOList;
    }
}




