package cn.tecgui.bigdata.service.app;

import cn.tecgui.bigdata.domain.app.AppComments;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.app.CommonVO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.util.List;

/**
 * @author LL318
 * @description 针对表【app_common(评论管理)】的数据库操作Service
 * @createDate 2024-10-30 14:25:34
 */
public interface AppCommentsService extends IService<AppComments> {

    List<CommonVO> selectCommonByPageId(String id) throws JsonProcessingException;

    List<LabelValueBO> selectWeeklyCount();
}
