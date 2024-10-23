package cn.tecgui.sso.service.impl;

import cn.tecgui.sso.domain.SysClient;
import cn.tecgui.sso.mapper.SysClientMapper;
import cn.tecgui.sso.service.SysClientService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
* @author LL318
* @description 针对表【sys_client】的数据库操作Service实现
* @createDate 2024-10-17 00:12:41
*/
@Service
public class SysClientServiceImpl extends ServiceImpl<SysClientMapper, SysClient>
    implements SysClientService{

    private final SysClientMapper sysClientMapper;

    public SysClientServiceImpl(SysClientMapper sysClientMapper) {
        this.sysClientMapper = sysClientMapper;
    }

    @Override
    public List<SysClient> selectList() {
        QueryWrapper<SysClient> queryWrapper = new QueryWrapper<>();
        return sysClientMapper.selectList(queryWrapper);
    }
}




