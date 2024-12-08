package cn.tecgui.bigdata.mapper.visualization;

import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface BaseSelectMapper extends BaseMapper<Object> {
    List<LabelValueBO> getWordsList();
}
