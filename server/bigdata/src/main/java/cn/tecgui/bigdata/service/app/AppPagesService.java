package cn.tecgui.bigdata.service.app;

import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.app.PagePublicVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【app_pages(贴子)】的数据库操作Service
 * @createDate 2024-10-30 14:25:34
 */
public interface AppPagesService extends IService<AppPages> {

    List<AppPages> selectHomeList();

    List<PagePublicVo> selectMyPageList(long loginIdAsLong);

    List<AppPages> flaskList(List<String> ids);

    List<LabelValueBO> selectWeeklyCount();
}
