package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppComments;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.app.CommonVO;
import cn.tecgui.bigdata.mapper.app.AppCommentsMapper;
import cn.tecgui.bigdata.service.app.AppCommentsService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author LL318
 * @description 针对表【app_common(评论管理)】的数据库操作Service实现
 * @createDate 2024-10-30 14:25:34
 */
@Service
public class AppCommentsServiceImpl extends ServiceImpl<AppCommentsMapper, AppComments>
        implements AppCommentsService {

    private final AppCommentsMapper appCommentsMapper;
    private final AppInfoUtils appInfoUtils;

    public AppCommentsServiceImpl(AppCommentsMapper appCommentsMapper, AppInfoUtils appInfoUtils) {
        this.appCommentsMapper = appCommentsMapper;
        this.appInfoUtils = appInfoUtils;
    }

    /**
     * 根据页面ID查询评论。
     *
     * @param id 需要查询的页面ID。
     * @return 如果找到匹配的评论，返回一个CommonVO列表；否则返回空列表。
     */
    @Override
    public List<CommonVO> selectCommonByPageId(String id) throws JsonProcessingException {
        List<AppComments> appCommentsList = appCommentsMapper.selectListByPageId(id);
        List<CommonVO> result = new ArrayList<>();
        Map<String, CommonVO> parentMap = new HashMap<>();
        for (AppComments appComments : appCommentsList) {
            CommonVO commonVO = new CommonVO(appComments);
            if (appComments.getForUser() != null) {
                commonVO.setForUser(appInfoUtils.getUserInfo(String.valueOf(appComments.getForUser())));
            }
            commonVO.setUser(appInfoUtils.getUserInfo(String.valueOf(appComments.getUserUid())));
            Long parentId = appComments.getParent();
            if (parentId == 0) {
                result.add(commonVO);
            } else {
                CommonVO parentVO = parentMap.get(String.valueOf(parentId));
                if (parentVO != null) {
                    parentVO.getChildren().add(commonVO);
                } else {
                    result.add(commonVO);
                }
            }
            parentMap.put(String.valueOf(appComments.getId()), commonVO);
        }
        return result;
    }

    /**
     * 获取过去一周的评论数量。
     *
     * @return 返回一个包含过去七天日期和对应评论数量的列表，如果某一天没有评论，则该天的评论数量为0。
     */
    @Override
    public List<LabelValueBO> selectWeeklyCount() {
        List<LabelValueBO> dbResults = appCommentsMapper.selectWeeklyCount();

        Map<LocalDate, Integer> commentsByDateMap = dbResults.stream()
                .collect(Collectors.toMap(
                        bo -> LocalDate.parse(bo.getLabel()),
                        LabelValueBO::getValue,
                        (existing, replacement) -> existing
                ));
        List<LocalDate> last7Days = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            last7Days.add(LocalDate.now().minusDays(i));
        }
        List<LabelValueBO> result = last7Days.stream()
                .map(date -> new LabelValueBO(
                        date.toString(),
                        commentsByDateMap.getOrDefault(date, 0)
                ))
                .collect(Collectors.toList());
        return result;
    }
}




