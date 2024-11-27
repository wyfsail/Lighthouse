package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.mapper.app.AppUserPageMethodMapper;
import cn.tecgui.bigdata.service.app.AppUserPageMethodService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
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
    implements AppUserPageMethodService{

    private final AppUserPageMethodMapper appUserPageMethodMapper;

    public AppUserPageMethodServiceImpl(AppUserPageMethodMapper appUserPageMethodMapper) {
        this.appUserPageMethodMapper = appUserPageMethodMapper;
    }

    /**
     * 获取每周的用户访问量。
     * @return 返回一个包含每周用户访问量的列表，每个元素是一个LabelValueBO对象，其中包含了标签和值的信息。
     */
    @Override
    public List<LabelValueBO> selectWeeklyCount() {
        List<LabelValueBO> dbResults =appUserPageMethodMapper.selectWeeklyCount();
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




