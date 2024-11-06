package cn.tecgui.clientbigdata.service;

import cn.tecgui.clientbigdata.domain.AppCommon;
import cn.tecgui.clientbigdata.entity.vo.CommonVO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author LL318
* @description 针对表【app_common(评论管理)】的数据库操作Service
* @createDate 2024-10-30 14:25:34
*/
public interface AppCommonService extends IService<AppCommon> {

    List<CommonVO> selectCommontByPageId(String id);
}
