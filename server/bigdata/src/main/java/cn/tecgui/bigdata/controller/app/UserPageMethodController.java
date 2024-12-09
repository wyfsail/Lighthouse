package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.app.AppUserPageMethod;
import cn.tecgui.bigdata.entity.vo.app.AppUserPageMethodDetailVO;
import cn.tecgui.bigdata.entity.vo.app.AppUserPageMethodVO;
import cn.tecgui.bigdata.entity.vo.sys.UserPublicInfoVO;
import cn.tecgui.bigdata.service.app.AppUserPageMethodService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/user/page/method")
@Tag(name = "用户行为接口")
public class UserPageMethodController {

    private final AppUserPageMethodService appUserPageMethodService;
    private final AppInfoUtils appInfoUtils;

    public UserPageMethodController(AppUserPageMethodService appUserPageMethodService, AppInfoUtils appInfoUtils) {
        this.appUserPageMethodService = appUserPageMethodService;
        this.appInfoUtils = appInfoUtils;
    }

    /**
     * 添加用户页面方法。
     *
     * @return 如果添加成功，返回一个包含"添加成功"消息的SaResult对象。
     */
    @OperationLog(type = LogTypeEnum.DATA, msg = "行为数据上传", kind = OPerationEnum.UPLOAD)
    @Operation(summary = "行为数据上传")
    @PostMapping("/add")
    public SaResult addUserPageMethod(@RequestBody AppUserPageMethodVO appUserPageMethodVO) {
        AppUserPageMethod appUserPageMethod = new AppUserPageMethod(appUserPageMethodVO);
        boolean flag = appUserPageMethodService.save(appUserPageMethod);
        if (flag) {
            return SaResult.ok("添加成功");
        } else {
            return SaResult.error("添加失败");
        }
    }

    /**
     * 获取用户页面方法列表。
     *
     * @return 返回一个包含所有用户页面方法的列表，如果成功则返回SaResult.ok()。
     */
    @OperationLog(type = LogTypeEnum.SYS, msg = "行为数据列表获取", kind = OPerationEnum.SELECT)
    @Operation(summary = "行为数据列表")
    @GetMapping("/list")
    public SaResult getUserPageMethodList(@RequestParam("current") Integer current, @RequestParam("size") Integer size) throws JsonProcessingException {
        QueryWrapper<AppUserPageMethod> queryWrapper = new QueryWrapper<>();
        Page<AppUserPageMethod> page = new Page<>(current, size);
        Page<AppUserPageMethod> list = appUserPageMethodService.page(page, queryWrapper);
        System.out.println(list.getRecords().size());
        List<AppUserPageMethodDetailVO> result = new ArrayList<>();
        for (AppUserPageMethod appUserPageMethod : list.getRecords()) {
            AppUserPageMethodDetailVO vo = new AppUserPageMethodDetailVO();
            vo.setPage(appInfoUtils.getAppPages(String.valueOf(appUserPageMethod.getPage())));
            vo.setUser(new UserPublicInfoVO(appInfoUtils.getUserInfo(String.valueOf(appUserPageMethod.getUserUid()))));
            vo.setStartTime(String.valueOf(appUserPageMethod.getStartTime()));
            vo.setEndTime(String.valueOf(appUserPageMethod.getEndTime()));
            vo.setId(appUserPageMethod.getId());
            result.add(vo);
        }
        Page<AppUserPageMethodDetailVO> resultPage = new Page<>(current, size);
        resultPage.setRecords(result);
        resultPage.setCurrent(list.getCurrent());
        resultPage.setSize(list.getSize());
        resultPage.setTotal(list.getTotal());
        return SaResult.ok().setData(resultPage);
    }
}
