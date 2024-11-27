package cn.tecgui.bigdata.mapper.app;

import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author LL318
* @description 针对表【app_user_page_method(用户行为)】的数据库操作Mapper
* @createDate 2024-11-14 19:40:45
* @Entity cn.tecgui.bigdata.domain.app.AppUserPageMethod
*/
@Mapper
public interface AppUserPageMethodMapper extends BaseMapper<AppUserPageMethod> {

    List<LabelValueBO> selectWeeklyCount();
}




