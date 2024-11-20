package cn.tecgui.bigdata.service.impl;

import cn.tecgui.bigdata.domain.mongo.WebLog;
import cn.tecgui.bigdata.entity.vo.strcing.BaseInfo;
import cn.tecgui.bigdata.entity.vo.strcing.WebEventInfo;
import cn.tecgui.bigdata.service.MongoPlusService;
import com.anwen.mongo.conditions.query.QueryChainWrapper;
import com.anwen.mongo.mapper.BaseMapper;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MongoPlusServiceImpl implements MongoPlusService {
    
    private final BaseMapper baseMapper;

    public MongoPlusServiceImpl(BaseMapper baseMapper) {
        this.baseMapper = baseMapper;
    }

    @Override
    public boolean save(Object data) {
        return baseMapper.save(data);
    }
}
