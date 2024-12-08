package cn.tecgui.bigdata.service.visualization.impl;

import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.mapper.visualization.BaseSelectMapper;
import cn.tecgui.bigdata.service.visualization.BaseSelectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BaseSelectServiceImpl extends ServiceImpl<BaseSelectMapper, Object> implements BaseSelectService {
    
    private final BaseSelectMapper baseSelectMapper;

    public BaseSelectServiceImpl(BaseSelectMapper baseSelectMapper) {
        this.baseSelectMapper = baseSelectMapper;
    }

    /**
     * 获取词列表。
     * @return 返回一个包含LabelValueBO对象的列表，这些对象代表了从数据库中获取的词列表。
     */
    @Override
    public List<LabelValueBO> getWordsList() {
        return baseSelectMapper.getWordsList();
    }
}
