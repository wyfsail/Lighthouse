package cn.tecgui.clientbigdata.service.impl;

import cn.tecgui.clientbigdata.domain.AppCommon;
import cn.tecgui.clientbigdata.entity.vo.CommonVO;
import cn.tecgui.clientbigdata.mapper.AppCommonMapper;
import cn.tecgui.clientbigdata.service.AppCommonService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
* @author LL318
* @description 针对表【app_common(评论管理)】的数据库操作Service实现
* @createDate 2024-10-30 14:25:34
*/
@Service
public class AppCommonServiceImpl extends ServiceImpl<AppCommonMapper, AppCommon>
    implements AppCommonService{

    private final AppCommonMapper appCommonMapper;

    public AppCommonServiceImpl(AppCommonMapper appCommonMapper) {
        this.appCommonMapper = appCommonMapper;
    }

    /**
     * 根据页面ID查询评论。
     * @param id 需要查询的页面ID。
     * @return 如果找到匹配的评论，返回一个CommonVO列表；否则返回空列表。
     */
    @Override
    public List<CommonVO> selectCommontByPageId(String id) {
        List<AppCommon> appCommons = appCommonMapper.selectListByPageId(id);
        List<CommonVO> result = new ArrayList<>();
        Map<String, CommonVO> parentMap = new HashMap<>();
        for (AppCommon appCommon : appCommons) {
            CommonVO commonVO = new CommonVO(appCommon);
            Long parentId = appCommon.getParent();
            if (parentId ==0) {
                result.add(commonVO);
            } else {
                CommonVO parentVO = parentMap.get(String.valueOf(parentId));
                if (parentVO != null) {
                    parentVO.getChildren().add(commonVO);
                } else {
                    result.add(commonVO);
                }
            }
            parentMap.put(String.valueOf(appCommon.getId()), commonVO);
        }
        return result;
    }
}




