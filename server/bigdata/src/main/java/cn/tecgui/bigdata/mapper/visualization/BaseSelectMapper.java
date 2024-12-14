package cn.tecgui.bigdata.mapper.visualization;

import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.BodyDataVO;
import cn.tecgui.bigdata.entity.vo.GenderBullyingVO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface BaseSelectMapper extends BaseMapper<Object> {
    List<LabelValueBO> getWordsList();

    List<GenderBullyingVO> getGenderNumber();

    List<BodyDataVO> getBodyNumber();

    List<Map<String, Object>> getAgeGroupData();

    List<Map<String, Object>> getKindnessData();

    List<Map<String, Object>> getHelpData();

    List<Map<String, Object>> getMultipleData();

    long selectDataCount();

    List<Map<String, Object>> selectGenderData();

    List<Map<String, Object>> selectPsychologicalData();

    List<Map<String, Object>> selectAwarenessData();

    List<Map<String, Object>> selectAbsenceData();
}
