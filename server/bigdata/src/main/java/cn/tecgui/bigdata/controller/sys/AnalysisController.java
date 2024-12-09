package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppComments;
import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.bo.LabelValueBO;
import cn.tecgui.bigdata.entity.vo.common.NameValueVO;
import cn.tecgui.bigdata.entity.vo.sys.AppUserPageMethodVO;
import cn.tecgui.bigdata.service.app.AppCommentsService;
import cn.tecgui.bigdata.service.app.AppPagesService;
import cn.tecgui.bigdata.service.app.AppUserPageMethodService;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/sys/analysis")
@Tag(name = "后台数据分析")
public class AnalysisController {

    private final AppCommentsService appCommentsService;
    private final AppPagesService appPagesService;
    private final AppUserPageMethodService appUserPageMethodService;
    private final SysUserExtraService sysUserExtraService;
    private final AppInfoUtils appInfoUtils;

    public AnalysisController(AppCommentsService appCommentsService, AppPagesService appPagesService, AppUserPageMethodService appUserPageMethodService, SysUserExtraService sysUserExtraService, AppInfoUtils appInfoUtils) {
        this.appCommentsService = appCommentsService;
        this.appPagesService = appPagesService;
        this.appUserPageMethodService = appUserPageMethodService;
        this.sysUserExtraService = sysUserExtraService;
        this.appInfoUtils = appInfoUtils;
    }

    /**
     * 获取分析数据。
     *
     * @return 返回一个包含四个键值对的Map，分别是：commonTotal（通用数量），pagesTotal（页面数量），userTotal（用户数量）和userActiveTotal（活跃用户数量）。这些数据通过调用对应的服务方法获取。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取分析数据", kind = OPerationEnum.SELECT)
    @Operation(summary = "分析数据")
    @GetMapping("/numbers")
    public SaResult getAnalysis() {
        Map<String, Object> result = new HashMap<>();
        long commonNumber = appCommentsService.count();
        QueryWrapper<AppComments> queryWrapper = new QueryWrapper<>();
        queryWrapper.last("AND TO_DAYS(NOW()) - TO_DAYS(create_time) = 1");
        long commonLastDay = appCommentsService.count(queryWrapper);
        long pagesNumber = appPagesService.count();
        long userNumber = sysUserExtraService.count();
        long userActiveNumber = sysUserExtraService.selectNumberWeeklyActive();
        result.put("commentsTotal", commonNumber);
        result.put("commentsLastDay", commonLastDay);
        result.put("pagesTotal", pagesNumber);
        result.put("userTotal", userNumber);
        result.put("userActiveTotal", userActiveNumber);
        return SaResult.ok().setData(result);
    }

    /**
     * 获取一周内曲线
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取一周内曲线", kind = OPerationEnum.SELECT)
    @Operation(summary = "7日内数据列表")
    @GetMapping("/weekly/comments")
    public SaResult getWeeklyCommentsList() {
        Map<String, Object> result = new HashMap<>();
        List<LabelValueBO> comments = appCommentsService.selectWeeklyCount();
        List<LabelValueBO> pages = appPagesService.selectWeeklyCount();
        List<LabelValueBO> user = appUserPageMethodService.selectWeeklyCount();
        result.put("comments", comments);
        result.put("pages", pages);
        result.put("user", user);
        return SaResult.ok().setData(result);
    }

    /**
     * 获取页面用户行为列表
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取页面用户行为列表", kind = OPerationEnum.SELECT)
    @Operation(summary = "用户行为列表")
    @GetMapping("/method/user/page")
    public SaResult getUserMethodListByPage(int page, int size, int current) throws JsonProcessingException {
        Page<AppUserPageMethod> pageBO = new Page<>(current, size);
        QueryWrapper<AppUserPageMethod> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("page", page);
        Page<AppUserPageMethod> temp = appUserPageMethodService.page(pageBO, queryWrapper);
        Page<AppUserPageMethodVO> result = new Page<>();
        List<AppUserPageMethodVO> list = new ArrayList<>();
        for (AppUserPageMethod item : temp.getRecords()) {
            AppUserPageMethodVO vo = new AppUserPageMethodVO(item, appInfoUtils.getUserInfo(String.valueOf(item.getUserUid())));
            list.add(vo);
        }
        result.setCurrent(pageBO.getCurrent());
        result.setSize(pageBO.getSize());
        result.setTotal(temp.getTotal());
        result.setRecords(list);
        return SaResult.ok().setData(result);
    }

    /**
     * 用户分布数
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "用户分布数", kind = OPerationEnum.SELECT)
    @Operation(summary = "用户分布数")
    @GetMapping("/method/user/distribution")
    public SaResult getUserDistributionListByPage() {
        List<NameValueVO> result = sysUserExtraService.selectUserDistribution();
        return SaResult.ok().setData(result);
    }

    /**
     * 文章用户行为汇总
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "文章用户行为汇总", kind = OPerationEnum.SELECT)
    @Operation(summary = "文章用户行为汇总")
    @GetMapping("/method/page/distribution")
    public SaResult getUserDistributionListByPage(String page) {
        Map<String, Object> result = new HashMap<>();
        Map<String, Integer> time = appUserPageMethodService.selectTimeData(page);
        Map<String, Integer> like = appUserPageMethodService.selectLikeData(page);
        Map<String, Integer> comment = appUserPageMethodService.selectCommentData(page);
        Map<String, Object> timeList = new HashMap<>();
        timeList.put("min", time.get("min"));
        timeList.put("max", time.get("max"));
        timeList.put("avg", time.get("avg"));
        Map<String, Object> likeList = new HashMap<>();
        likeList.put("total", like.get("total"));
        likeList.put("noLike", like.get("no_like"));
        Map<String, Object> commentList = new HashMap<>();
        commentList.put("total", comment.get("total"));
        commentList.put("noComment", comment.get("no_comment"));
        result.put("time", timeList);
        result.put("like", likeList);
        result.put("comment", commentList);
        return SaResult.ok().setData(result);
    }
}
