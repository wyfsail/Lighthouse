package cn.tecgui.bigdata.service.app;

import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;
import java.util.Map;

/**
 * @author LL318
 * @description 针对表【app_user_page_method(用户行为)】的数据库操作Service
 * @createDate 2024-11-14 19:40:45
 */
public interface AppUserPageMethodService extends IService<AppUserPageMethod> {

    List<LabelValueBO> selectWeeklyCount();

    Map<String, Integer> selectTimeData(String page);

    Map<String, Integer> selectLikeData(String page);

    Map<String, Integer> selectCommentData(String page);
}
