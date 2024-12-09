package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.mapper.app.AppUserPageMethodMapper;
import cn.tecgui.bigdata.service.app.AppUserPageMethodService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author LL318
 * @description 针对表【app_user_page_method(用户行为)】的数据库操作Service实现
 * @createDate 2024-11-14 19:40:45
 */
@Service
public class AppUserPageMethodServiceImpl extends ServiceImpl<AppUserPageMethodMapper, AppUserPageMethod>
        implements AppUserPageMethodService {

    private final AppUserPageMethodMapper appUserPageMethodMapper;

    public AppUserPageMethodServiceImpl(AppUserPageMethodMapper appUserPageMethodMapper) {
        this.appUserPageMethodMapper = appUserPageMethodMapper;
    }

    /**
     * 获取每周的用户访问量。
     *
     * @return 返回一个包含每周用户访问量的列表，每个元素是一个LabelValueBO对象，其中包含了标签和值的信息。
     */
    @Override
    public List<LabelValueBO> selectWeeklyCount() {
        List<LabelValueBO> dbResults = appUserPageMethodMapper.selectWeeklyCount();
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

    /**
     * 获取时间数据。
     *
     * @return 返回一个包含时间数据的Map，其中键是字符串类型，值也是字符串类型。
     */
    @Override
    public Map<String, Integer> selectTimeData(String page) {
        return appUserPageMethodMapper.selectTimeData(page);
    }

    /**
     * 获取点赞的数据。
     *
     * @return 返回一个点赞数据的Map，其中键是数据的名称，值是对应的数据内容。
     */
    @Override
    public Map<String, Integer> selectLikeData(String page) {
        return appUserPageMethodMapper.selectLikeData(page);
    }

    /**
     * 获取评论数据。
     *
     * @return 返回一个包含评论数据的Map，其中键是评论的ID，值是评论的内容。
     */
    @Override
    public Map<String, Integer> selectCommentData(String page) {
        return appUserPageMethodMapper.selectCommentData(page);
    }
}




