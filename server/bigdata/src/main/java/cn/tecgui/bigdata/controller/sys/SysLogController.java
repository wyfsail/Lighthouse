package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.sys.SysLog;
import cn.tecgui.bigdata.entity.UserInfo;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import cn.tecgui.bigdata.entity.vo.sys.SysLogVO;
import cn.tecgui.bigdata.entity.vo.sys.UserPublicInfoVO;
import cn.tecgui.bigdata.service.sys.SysLogService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/sys/log")
@Tag(name = "系统日志")
public class SysLogController {
    
    private final SysLogService sysLogService;
    private final AppInfoUtils appInfoUtils;

    public SysLogController(SysLogService sysLogService, AppInfoUtils appInfoUtils) {
        this.sysLogService = sysLogService;
        this.appInfoUtils = appInfoUtils;
    }

    /**
     * 获取系统日志列表。
     * @param size 当前页码。
     * @param current 每页显示的记录数。
     * @return 返回一个包含系统日志信息的分页对象，如果处理过程中发生异常，则抛出JsonProcessingException。
     */
    @Operation(summary = "获取系统日志列表")
    @GetMapping("/list")
    public SaResult list(int size, int current) throws JsonProcessingException {
        Page<SysLog> logPage=new Page<>(current,size);
        Page<SysLog> sysLogList=sysLogService.page(logPage);
        Page<SysLogVO> voPage=new Page<SysLogVO>();
        List<SysLogVO> result=new ArrayList<>();
        for (SysLog sysLog : sysLogList.getRecords()) {
            UserInfoVO user=appInfoUtils.getUserInfo(String.valueOf(sysLog.getUserUid()));
            SysLogVO vo=new SysLogVO(sysLog,user);
            result.add(vo);
        }
        voPage.setRecords(result);
        voPage.setTotal(sysLogList.getTotal());
        voPage.setSize(size);
        voPage.setCurrent(current);
        return SaResult.ok().setData(voPage);
    }
}
