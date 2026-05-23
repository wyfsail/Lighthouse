package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppTreeHole;
import cn.tecgui.bigdata.service.app.AppTreeHoleService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 预警管理模块
 */
@RestController
@RequestMapping("/sys/warning")
@Tag(name = "SYS-预警管理")
@RequiredArgsConstructor
@SaCheckLogin
public class WarningController {

    private final AppTreeHoleService treeHoleService;

    @GetMapping("/list")
    @Operation(summary = "获取风险帖子列表")
    public SaResult getWarningList() {
        List<AppTreeHole> list = treeHoleService.list(
                new LambdaQueryWrapper<AppTreeHole>()
                        .eq(AppTreeHole::getStatus, "WARNING")
                        .eq(AppTreeHole::getDeleted, 0)
                        .orderByDesc(AppTreeHole::getCreateTime)
        );
        return SaResult.ok().setData(list);
    }

    @PostMapping("/handle")
    @Operation(summary = "处理预警")
    public SaResult handleWarning(@RequestBody Map<String, Object> body) {
        String idStr = (String) body.get("id");
        String action = (String) body.get("action"); // IGNORE, RESOLVED
        Long id = Long.parseLong(idStr);

        AppTreeHole post = treeHoleService.getById(id);
        if (post == null) {
            return SaResult.error("帖子不存在");
        }

        if ("IGNORE".equals(action)) {
            post.setStatus("NORMAL"); // 标记为正常，忽略
        } else if ("RESOLVED".equals(action)) {
            post.setStatus("RESOLVED"); // 已处理
        }
        
        treeHoleService.updateById(post);
        return SaResult.ok("处理成功");
    }

    @GetMapping("/summary")
    @Operation(summary = "获取预警大盘概要")
    public SaResult warningSummary() {
        long totalSlots = treeHoleService.count(
                new LambdaQueryWrapper<AppTreeHole>().eq(AppTreeHole::getDeleted, 0));

        long warningCount = treeHoleService.count(
                new LambdaQueryWrapper<AppTreeHole>().eq(AppTreeHole::getDeleted, 0)
                        .eq(AppTreeHole::getStatus, "WARNING"));

        long resolvedCount = treeHoleService.count(
                new LambdaQueryWrapper<AppTreeHole>().eq(AppTreeHole::getDeleted, 0)
                        .eq(AppTreeHole::getStatus, "RESOLVED"));

        long normalCount = treeHoleService.count(
                new LambdaQueryWrapper<AppTreeHole>().eq(AppTreeHole::getDeleted, 0)
                        .eq(AppTreeHole::getStatus, "NORMAL"));

        LocalDate today = LocalDate.now();
        LocalDateTime todayStart = today.atStartOfDay();
        long todayWarningCount = treeHoleService.count(
                new LambdaQueryWrapper<AppTreeHole>().eq(AppTreeHole::getDeleted, 0)
                        .eq(AppTreeHole::getStatus, "WARNING")
                        .ge(AppTreeHole::getCreateTime, todayStart));

        List<AppTreeHole> recentWarnings = treeHoleService.list(
                new LambdaQueryWrapper<AppTreeHole>().eq(AppTreeHole::getDeleted, 0)
                        .eq(AppTreeHole::getStatus, "WARNING")
                        .orderByDesc(AppTreeHole::getCreateTime)
                        .last("LIMIT 3"));

        Map<String, Long> typeCounts = recentWarnings.stream()
                .collect(Collectors.groupingBy(AppTreeHole::getType, Collectors.counting()));

        List<Map<String, Object>> typeDistribution = new ArrayList<>();
        typeCounts.forEach((type, count) -> {
            Map<String, Object> entry = new HashMap<>();
            entry.put("type", type == null ? "其他" : type);
            entry.put("count", count);
            typeDistribution.add(entry);
        });

        List<Map<String, Object>> recentHighlights = recentWarnings.stream().map(item -> {
            Map<String, Object> highlight = new HashMap<>();
            highlight.put("id", item.getId());
            highlight.put("type", item.getType());
            highlight.put("content", item.getContent());
            highlight.put("createTime", item.getCreateTime());
            return highlight;
        }).collect(Collectors.toList());

        Map<String, Object> result = new HashMap<>();
        result.put("totalPosts", totalSlots);
        result.put("warningCount", warningCount);
        result.put("resolvedCount", resolvedCount);
        result.put("normalCount", normalCount);
        result.put("todayWarningCount", todayWarningCount);
        result.put("typeDistribution", typeDistribution);
        result.put("recentWarnings", recentHighlights);
        result.put("aiCareEnabled", warningCount > 0);

        return SaResult.ok().setData(result);
    }
}
