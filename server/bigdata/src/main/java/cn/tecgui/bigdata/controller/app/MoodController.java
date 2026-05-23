package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppMoodLog;
import cn.tecgui.bigdata.service.app.AppMoodLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.Map;

/**
 * 心情打卡接口
 */
@RestController
@RequestMapping("/app/mood")
@Tag(name = "APP-心情打卡")
@RequiredArgsConstructor
@Slf4j
public class MoodController {

    private final AppMoodLogService moodLogService;

    /**
     * 记录今日心情
     */
    @PostMapping("/add")
    @Operation(summary = "记录心情")
    @SaCheckLogin
    public SaResult addMood(@RequestBody Map<String, String> payload) {
        String mood = payload.getOrDefault("mood", "");
        String note = payload.getOrDefault("note", "");

        if (!StringUtils.hasText(mood)) {
            return SaResult.error("心情不能为空");
        }

        AppMoodLog moodLog = new AppMoodLog();
        moodLog.setUid(StpUtil.getLoginIdAsLong());
        moodLog.setMood(mood);
        moodLog.setNote(note);
        moodLog.setCreateTime(new Date());

        boolean saved = moodLogService.save(moodLog);
        if (saved) {
            return SaResult.ok("已记录");
        }

        log.warn("心情记录保存失败，uid={}, mood={}", moodLog.getUid(), mood);
        return SaResult.error("保存失败，请稍后重试");
    }
}

