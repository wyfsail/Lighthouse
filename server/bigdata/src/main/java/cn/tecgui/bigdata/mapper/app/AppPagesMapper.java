package cn.tecgui.bigdata.mapper.app;

import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【app_pages(贴子)】的数据库操作Mapper
 * @createDate 2024-10-30 14:25:34
 * @Entity cn.tecgui.bigdata.domain.app.AppPages
 */
@Mapper
public interface AppPagesMapper extends BaseMapper<AppPages> {

    List<AppPages> selectRandomList();

    List<AppPages> flaskList(@Param("ids") List<String> ids);

    List<LabelValueBO> selectWeeklyCount();
}




