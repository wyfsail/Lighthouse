package cn.tecgui.bigdata.service.sys.impl;

import cn.tecgui.bigdata.domain.sys.SysMenu;
import cn.tecgui.bigdata.entity.vo.sys.SysMenuVO;
import cn.tecgui.bigdata.mapper.sys.SysMenuMapper;
import cn.tecgui.bigdata.service.sys.SysMenuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
* @author LL318
* @description 针对表【sys_menu(目录表)】的数据库操作Service实现
*/
@Service
@Slf4j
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
            }
        }
        for (SysMenu sysMenu : sysMenus) {
            for (SysMenuVO sysMenuVO : sysMenuVOList) {
                log.info("id:{},parent:{},result:{}",sysMenuVO.getId(),sysMenu.getParent(),Objects.equals(sysMenuVO.getId(), sysMenu.getParent()));
                if (Objects.equals(sysMenuVO.getId(), sysMenu.getParent())) {
                    sysMenuVO.putChildren(new SysMenuVO(sysMenu));
                }
            }
        }
        //将结果按照id进行排序
        sysMenuVOList.sort((o1, o2) -> {
            if (o1.getId() > o2.getId()) {
                return 1;
            } else if (Objects.equals(o1.getId(), o2.getId())) {
                return 0;
            } else {
                return -1;
            }
        });
        return sysMenuVOList;
    }
}




