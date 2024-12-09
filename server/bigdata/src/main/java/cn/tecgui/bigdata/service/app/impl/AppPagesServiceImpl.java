package cn.tecgui.bigdata.service.app.impl;

import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.app.PagePublicVo;
import cn.tecgui.bigdata.mapper.app.AppPagesMapper;
import cn.tecgui.bigdata.service.app.AppPagesService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author LL318
 * @description 针对表【app_pages(贴子)】的数据库操作Service实现
 * @createDate 2024-10-30 14:25:34
 */
@Service
public class AppPagesServiceImpl extends ServiceImpl<AppPagesMapper, AppPages>
        implements AppPagesService {
    private final AppPagesMapper mapper;

    public AppPagesServiceImpl(AppPagesMapper mapper) {
        this.mapper = mapper;
    }

    /**
     * 获取首页列表。
     *
     * @return 返回一个包含随机选择的AppPages对象的列表。
     */
    @Override
    public List<AppPages> selectHomeList() {
        return mapper.selectRandomList();
    }

    /**
     * 获取用户页面列表。
     *
     * @param loginIdAsLong 用户的登录ID。
     * @return 如果用户存在，返回该用户的页面列表；否则返回空列表。
     */
    @Override
    public List<PagePublicVo> selectMyPageList(long loginIdAsLong) {
        QueryWrapper<AppPages> wrapper = new QueryWrapper<>();
        wrapper.eq("user_uid", loginIdAsLong);
        List<AppPages> res = mapper.selectList(wrapper);
        List<PagePublicVo> pagePublicVoList = new ArrayList<>();
        for (AppPages appPages : res) {
            PagePublicVo pagePublicVo = new PagePublicVo(appPages);
            pagePublicVoList.add(pagePublicVo);
        }
        return pagePublicVoList;
    }

    @Override
    public List<AppPages> flaskList(List<String> ids) {
        return mapper.flaskList(ids);
    }

    @Override
    public List<LabelValueBO> selectWeeklyCount() {
        List<LabelValueBO> dbResults = mapper.selectWeeklyCount();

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




