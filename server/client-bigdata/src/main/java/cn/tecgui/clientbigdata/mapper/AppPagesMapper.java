package cn.tecgui.clientbigdata.mapper;

import cn.tecgui.clientbigdata.domain.AppPages;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author LL318
* @description 针对表【app_pages(贴子)】的数据库操作Mapper
* @createDate 2024-10-30 14:25:34
* @Entity cn.tecgui.clientbigdata.domain.AppPages
*/
@Mapper
public interface AppPagesMapper extends BaseMapper<AppPages> {

    List<AppPages> selectRandomList();
}




