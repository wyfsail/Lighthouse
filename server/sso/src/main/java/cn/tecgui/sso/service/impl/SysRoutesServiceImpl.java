package cn.tecgui.sso.service.impl;

import cn.tecgui.sso.domain.SysRoutes;
import cn.tecgui.sso.mapper.SysRoutesMapper;
import cn.tecgui.sso.service.SysRoutesService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【sys_routes】的数据库操作Service实现
 * @createDate 2024-10-17 00:12:41
 */
@Service
public class SysRoutesServiceImpl extends ServiceImpl<SysRoutesMapper, SysRoutes>
        implements SysRoutesService {
    private final SysRoutesMapper sysRoutesMapper;

    public SysRoutesServiceImpl(SysRoutesMapper sysRoutesMapper) {
        this.sysRoutesMapper = sysRoutesMapper;
    }

    @Override
    public List<SysRoutes> getAllRoutesList() {
        QueryWrapper<SysRoutes> queryWrapper = new QueryWrapper<>();
        queryWrapper.last("and id>=0");
        return sysRoutesMapper.selectList(queryWrapper);
    }
}




