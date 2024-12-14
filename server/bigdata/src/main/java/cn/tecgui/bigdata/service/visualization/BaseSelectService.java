package cn.tecgui.bigdata.service.visualization;

import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.BodyDataVO;
import cn.tecgui.bigdata.entity.vo.GenderBullyingVO;

import java.util.List;
import java.util.Map;

public interface BaseSelectService {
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

    List<Map<String, Object>> selectAbsenceData();

    List<Map<String, Object>> selectAwarenessData();
}
