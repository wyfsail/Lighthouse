package cn.tecgui.bigdata.mapper.app;

import cn.tecgui.bigdata.domain.app.AppComments;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【app_common(评论管理)】的数据库操作Mapper
 * @createDate 2024-10-30 14:25:34
 * @Entity cn.tecgui.bigdata.domain.app.AppCommon
 */
@Mapper
public interface AppCommentsMapper extends BaseMapper<AppComments> {

    List<AppComments> selectListByPageId(String id);

    List<LabelValueBO> selectWeeklyCount();
}




