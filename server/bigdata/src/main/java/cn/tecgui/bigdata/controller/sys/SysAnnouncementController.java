package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.annotations.LogTypeEnum;
import cn.tecgui.bigdata.annotations.OPerationEnum;
import cn.tecgui.bigdata.annotations.OperationLog;
import cn.tecgui.bigdata.domain.sys.SysAnnouncement;
import cn.tecgui.bigdata.service.sys.SysAnnouncementService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

/**
 * 通知公告管理
 */
@RestController
@RequestMapping("/sys/announcement")
@Tag(name = "SYS-通知公告管理")
@RequiredArgsConstructor
@SaCheckLogin
public class SysAnnouncementController {

    private final SysAnnouncementService announcementService;

    /**
     * 获取通知公告列表（分页）
     */
    @GetMapping("/list")
    @Operation(summary = "获取通知公告列表")
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取通知公告列表", kind = OPerationEnum.SELECT)
    public SaResult getList(@RequestParam(defaultValue = "1") int current,
                            @RequestParam(defaultValue = "10") int size) {
        Page<SysAnnouncement> page = new Page<>(current, size);
        Page<SysAnnouncement> result = announcementService.page(page,
                new LambdaQueryWrapper<SysAnnouncement>()
                        .orderByDesc(SysAnnouncement::getCreateTime)
        );
        return SaResult.ok().setData(result);
    }

    /**
     * 创建通知公告
     */
    @PostMapping("/create")
    @Operation(summary = "创建通知公告")
    @OperationLog(type = LogTypeEnum.SYS, msg = "创建通知公告", kind = OPerationEnum.INSERT)
    public SaResult create(@RequestBody SysAnnouncement announcement) {
        announcement.setCreatorId(StpUtil.getLoginIdAsLong());
        announcement.setCreatorName("管理员"); // TODO: 从SSO获取真实姓名
        announcement.setCreateTime(LocalDateTime.now());
        announcement.setUpdateTime(LocalDateTime.now());
        
        boolean success = announcementService.save(announcement);
        if (success) {
            return SaResult.ok("创建成功");
        } else {
            return SaResult.error("创建失败");
        }
    }

    /**
     * 删除通知公告
     */
    @PostMapping("/delete")
    @Operation(summary = "删除通知公告")
    @OperationLog(type = LogTypeEnum.SYS, msg = "删除通知公告", kind = OPerationEnum.DELETE)
    public SaResult delete(@RequestParam Long id) {
        boolean success = announcementService.removeById(id);
        if (success) {
            return SaResult.ok("删除成功");
        } else {
            return SaResult.error("删除失败");
        }
    }

    /**
     * 更新通知公告
     */
    @PostMapping("/update")
    @Operation(summary = "更新通知公告")
    @OperationLog(type = LogTypeEnum.SYS, msg = "更新通知公告", kind = OPerationEnum.UPDATE)
    public SaResult update(@RequestBody SysAnnouncement announcement) {
        announcement.setUpdateTime(LocalDateTime.now());
        boolean success = announcementService.updateById(announcement);
        if (success) {
            return SaResult.ok("更新成功");
        } else {
            return SaResult.error("更新失败");
        }
    }

    /**
     * 获取通知公告详情
     */
    @GetMapping("/detail/{id}")
    @Operation(summary = "获取通知公告详情")
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取通知公告详情", kind = OPerationEnum.SELECT)
    public SaResult getDetail(@PathVariable Long id) {
        SysAnnouncement announcement = announcementService.getById(id);
        if (announcement != null) {
            return SaResult.ok().setData(announcement);
        } else {
            return SaResult.error("通知公告不存在");
        }
    }

    /**
     * 获取最新通知公告（移动端专用）
     */
    @GetMapping("/latest")
    @Operation(summary = "获取最新通知公告")
    @OperationLog(type = LogTypeEnum.SYS, msg = "获取最新通知公告", kind = OPerationEnum.SELECT)
    public SaResult getLatest(@RequestParam(defaultValue = "5") int limit) {
        Page<SysAnnouncement> page = new Page<>(1, limit);
        Page<SysAnnouncement> result = announcementService.page(page,
                new LambdaQueryWrapper<SysAnnouncement>()
                        .orderByDesc(SysAnnouncement::getCreateTime)
        );
        return SaResult.ok().setData(result.getRecords());
    }
}


