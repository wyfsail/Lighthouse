package cn.tecgui.bigdata.service.impl;


import cn.tecgui.bigdata.service.MongoPlusService;
import com.anwen.mongo.mapper.BaseMapper;
import org.springframework.stereotype.Service;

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
