package cn.tecgui.clientbigdata.service.impl;

import cn.tecgui.clientbigdata.entity.vo.CommonVO;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import cn.tecgui.clientbigdata.domain.AppCommon;
import cn.tecgui.clientbigdata.service.AppCommonService;
import cn.tecgui.clientbigdata.mapper.AppCommonMapper;
import org.springframework.stereotype.Service;

import java.util.*;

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
        // 从数据库中获取评论列表
        List<AppCommon> appCommons = appCommonMapper.selectListByPageId(id);
        // 用于存储最终结果的列表
        List<CommonVO> result = new ArrayList<>();
        // 用于快速查找父节点的映射表
        Map<String, CommonVO> parentMap = new HashMap<>();

        for (AppCommon appCommon : appCommons) {
            CommonVO commonVO = new CommonVO(appCommon);
            Long parentId = appCommon.getParent();

            // 如果当前评论没有父节点，则直接添加到结果列表中
            if (parentId ==0) {
                result.add(commonVO);
            } else {
                // 查找父节点并添加当前评论作为子节点
                CommonVO parentVO = parentMap.get(String.valueOf(parentId));
                if (parentVO != null) {
                    parentVO.getChildren().add(commonVO);
                } else {
                    // 如果找不到父节点，说明数据可能有问题，可以选择记录日志或抛出异常
                    result.add(commonVO); // 这里选择直接添加到结果列表中
                }
            }
            // 将当前评论添加到映射表中，以便后续查找父节点
            parentMap.put(String.valueOf(appCommon.getId()), commonVO);
        }
        return result;
    }
}




