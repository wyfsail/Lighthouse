package cn.tecgui.bigdata.service.visualization.impl;

import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.BodyDataVO;
import cn.tecgui.bigdata.entity.vo.GenderBullyingVO;
import cn.tecgui.bigdata.mapper.visualization.BaseSelectMapper;
import cn.tecgui.bigdata.service.visualization.BaseSelectService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class BaseSelectServiceImpl extends ServiceImpl<BaseSelectMapper, Object> implements BaseSelectService {

    private final BaseSelectMapper baseSelectMapper;

    public BaseSelectServiceImpl(BaseSelectMapper baseSelectMapper) {
        this.baseSelectMapper = baseSelectMapper;
    }

    /**
     * 获取词列表。
     *
     * @return 返回一个包含LabelValueBO对象的列表，这些对象代表了从数据库中获取的词列表。
     */
    @Override
    public List<LabelValueBO> getWordsList() {
        return baseSelectMapper.getWordsList();
    }

    /**
     * 获取性别数量。
     *
     * @return 返回一个LabelValueBO列表。
     */
    @Override
    public List<GenderBullyingVO> getGenderNumber() {
        List<GenderBullyingVO> result = baseSelectMapper.getGenderNumber();
        result.get(0).setGender("男");
        result.get(1).setGender("女");
        return result;
    }

    /**
     * 获取身体数据列表。
     *
     * @return 返回一个空的身体数据列表。
     */
    @Override
    public List<BodyDataVO> getBodyNumber() {
        List<BodyDataVO> result = baseSelectMapper.getBodyNumber();
        result.get(0).setStatus("正常");
        result.get(1).setStatus("过轻");
        result.get(2).setStatus("过重");
        return baseSelectMapper.getBodyNumber();
    }

    @Override
    public List<Map<String, Object>> getAgeGroupData() {
        return baseSelectMapper.getAgeGroupData();
    }

    @Override
    public List<Map<String, Object>> getKindnessData() {
        return baseSelectMapper.getKindnessData();
    }

    @Override
    public List<Map<String, Object>> getHelpData() {
        return baseSelectMapper.getHelpData();
    }

    @Override
    public List<Map<String, Object>> getMultipleData() {
        return baseSelectMapper.getMultipleData();
    }

    @Override
    public long selectDataCount() {
        return baseSelectMapper.selectDataCount();
    }

    @Override
    public List<Map<String, Object>> selectGenderData() {
        return baseSelectMapper.selectGenderData();
    }

    @Override
    public List<Map<String, Object>> selectPsychologicalData() {
        return  baseSelectMapper.selectPsychologicalData();
    }

    @Override
    public List<Map<String, Object>> selectAbsenceData() {
        return baseSelectMapper.selectAbsenceData();
    }

    @Override
    public List<Map<String, Object>> selectAwarenessData() {
        return baseSelectMapper.selectAwarenessData();
    }
}
