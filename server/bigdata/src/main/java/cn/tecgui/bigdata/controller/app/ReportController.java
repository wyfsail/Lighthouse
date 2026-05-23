package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppMoodLog;
import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.service.app.AppMoodLogService;
import cn.tecgui.bigdata.service.app.AppPagesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 情感周报接口
 */
@RestController
@RequestMapping("/app/report")
@Tag(name = "APP-情感周报")
@RequiredArgsConstructor
@Slf4j
public class ReportController {

    private final AppMoodLogService moodLogService;
    private final AppPagesService appPagesService;

    @GetMapping("/weekly")
    @Operation(summary = "生成本周情感周报")
    @SaCheckLogin
    public SaResult weekly() {
        Long uid = StpUtil.getLoginIdAsLong();
        Date sevenDaysAgoDate = Date.from(LocalDate.now().minusDays(7).atStartOfDay(ZoneId.systemDefault()).toInstant());
        LocalDateTime sevenDaysAgo = LocalDateTime.now().minusDays(7);

        List<AppMoodLog> moods = moodLogService.list(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<AppMoodLog>()
                        .eq(AppMoodLog::getUid, uid)
                        .ge(AppMoodLog::getCreateTime, sevenDaysAgoDate)
                        .orderByAsc(AppMoodLog::getCreateTime)
        );

        List<AppPages> pages = appPagesService.list(
                new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<AppPages>()
                        .eq(AppPages::getUserUid, uid)
                        .ge(AppPages::getCreateTime, sevenDaysAgo)
                        .orderByAsc(AppPages::getCreateTime)
        );

        String report = buildReport(moods, pages);
        return SaResult.ok().setData(report);
    }

    private String buildReport(List<AppMoodLog> moods, List<AppPages> pages) {
        if ((moods == null || moods.isEmpty()) && (pages == null || pages.isEmpty())) {
            return "【本周心情概览】\n- 本周还没有记录到心情或分享内容。\n- 试着记录一次今日心情，帮你积累专属的情绪轨迹。\n\n【小提示】\n- 需要帮忙时可以随时打开树洞或联系辅导员，平台会一直陪着你。";
        }

        Map<String, Long> moodCount = Optional.ofNullable(moods).orElse(Collections.emptyList())
                .stream()
                .collect(Collectors.groupingBy(AppMoodLog::getMood, Collectors.counting()));

        long totalMood = Optional.ofNullable(moods).orElse(Collections.emptyList()).size();
        long positiveMood = moodCount.getOrDefault("开心", 0L) + moodCount.getOrDefault("平静", 0L);
        long tensionMood = moodCount.getOrDefault("焦虑", 0L) + moodCount.getOrDefault("疲惫", 0L) + moodCount.getOrDefault("沮丧", 0L);
        long postCount = Optional.ofNullable(pages).orElse(Collections.emptyList()).size();

        String latestNote = Optional.ofNullable(moods).orElse(Collections.emptyList()).stream()
                .filter(m -> m.getNote() != null && !m.getNote().trim().isEmpty())
                .max(Comparator.comparing(AppMoodLog::getCreateTime))
                .map(m -> m.getNote())
                .orElse("");

        Instant latestActive = findLatestActive(moods, pages);
        String activeDesc = formatActiveDesc(latestActive);

        StringBuilder sb = new StringBuilder();
        sb.append("【本周心情概览】\n");
        sb.append("- 心情打卡：").append(totalMood).append(" 次");
        if (totalMood > 0) {
            sb.append("（开心 ").append(moodCount.getOrDefault("开心", 0L))
                    .append("，平静 ").append(moodCount.getOrDefault("平静", 0L))
                    .append("，焦虑 ").append(moodCount.getOrDefault("焦虑", 0L))
                    .append("，疲惫 ").append(moodCount.getOrDefault("疲惫", 0L))
                    .append("，沮丧 ").append(moodCount.getOrDefault("沮丧", 0L))
                    .append("）");
        }
        sb.append("\n");
        sb.append("- 发帖/分享：").append(postCount).append(" 条\n");
        sb.append("- 最近活跃：").append(activeDesc).append("\n");
        if (!latestNote.isEmpty()) {
            sb.append("- 最近的备注：").append(latestNote).append("\n");
        }

        sb.append("\n【情绪趋势】\n");
        sb.append("- 积极与平稳情绪：").append(positiveMood).append(" 次\n");
        sb.append("- 紧张/疲惫情绪：").append(tensionMood).append(" 次\n");
        if (tensionMood >= 3) {
            sb.append("- 观察到本周有多次焦虑或疲惫，记得适当休息并和信任的人聊聊。\n");
        } else if (positiveMood > tensionMood) {
            sb.append("- 本周整体情绪以平稳和积极为主，继续保持这份节奏。\n");
        } else {
            sb.append("- 情绪有波动，留一点时间给自己，做点喜欢的事会有帮助。\n");
        }

        sb.append("\n【下周小目标】\n");
        sb.append("- 每天用一句话记录心情，持续关注自己的变化。\n");
        sb.append("- 感到压力时，尝试深呼吸或短暂散步放松一下。\n");
        sb.append("- 如果需要支持，随时可以在树洞留言或联系辅导员。");

        return sb.toString();
    }

    private Instant findLatestActive(List<AppMoodLog> moods, List<AppPages> pages) {
        Instant latest = null;
        if (moods != null) {
            for (AppMoodLog mood : moods) {
                if (mood.getCreateTime() != null) {
                    Instant t = mood.getCreateTime().toInstant();
                    if (latest == null || t.isAfter(latest)) {
                        latest = t;
                    }
                }
            }
        }
        if (pages != null) {
            for (AppPages page : pages) {
                if (page.getCreateTime() != null) {
                    Instant t = page.getCreateTime().atZone(ZoneId.systemDefault()).toInstant();
                    if (latest == null || t.isAfter(latest)) {
                        latest = t;
                    }
                }
            }
        }
        return latest;
    }

    private String formatActiveDesc(Instant latestActive) {
        if (latestActive == null) {
            return "暂无记录";
        }
        LocalDateTime activeTime = LocalDateTime.ofInstant(latestActive, ZoneId.systemDefault());
        long days = java.time.Duration.between(activeTime, LocalDateTime.now()).toDays();
        if (days == 0) {
            return "今天有更新";
        }
        if (days == 1) {
            return "昨天有更新";
        }
        if (days <= 7) {
            return days + " 天前有更新";
        }
        return activeTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
}

