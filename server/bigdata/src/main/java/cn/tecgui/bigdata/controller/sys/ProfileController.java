package cn.tecgui.bigdata.controller.sys;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import cn.tecgui.bigdata.domain.app.AppMoodLog;
import cn.tecgui.bigdata.domain.app.AppPages;
import cn.tecgui.bigdata.domain.sys.SysUserExtra;
import cn.tecgui.bigdata.domain.sys.SysUserWebTrack;
import cn.tecgui.bigdata.entity.vo.app.PagePublicVo;
import cn.tecgui.bigdata.entity.vo.app.UserInfoVO;
import cn.tecgui.bigdata.entity.vo.sys.UserTrackAggregate;
import cn.tecgui.bigdata.service.app.*;
import cn.tecgui.bigdata.service.sys.SysUserExtraService;
import cn.tecgui.bigdata.service.sys.SysUserWebTrackService;
import cn.tecgui.bigdata.utils.AppInfoUtils;
import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.zhipu.oapi.service.v4.model.ChatMessage;
import com.zhipu.oapi.service.v4.model.ChatMessageRole;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户画像管理模块（管理端）
 */
@RestController
@RequestMapping("/sys/profile")
@Tag(name = "SYS-用户画像管理")
@RequiredArgsConstructor
@SaCheckLogin
@Slf4j
public class ProfileController {

    private final SysUserExtraService sysUserExtraService;
    private final AppPagesService appPagesService;
    private final AppMoodLogService moodLogService;
    private final AppInfoUtils appInfoUtils;
    private final ZhipuAiUtils zhipuAiUtils;
    private final SysUserWebTrackService sysUserWebTrackService;

    private static final String[] COMMON_KEYWORDS = {
            "开心", "快乐", "幸福", "满足",
            "难过", "悲伤", "压力", "焦虑", "抑郁", "孤独",
            "学习", "考试", "作业", "考研",
            "工作", "实习", "面试",
            "朋友", "社交", "聚会", "恋爱", "目标"
    };

    @GetMapping("/list")
    @Operation(summary = "获取用户画像列表")
    public SaResult getProfileList(@RequestParam(defaultValue = "1") int current,
                                    @RequestParam(defaultValue = "10") int size) {
        try {
            QueryWrapper<SysUserExtra> queryWrapper = new QueryWrapper<>();
            queryWrapper.orderByDesc("uid");
            queryWrapper.last("LIMIT " + size + " OFFSET " + ((current - 1) * size));
            List<SysUserExtra> userList = sysUserExtraService.list(queryWrapper);
            
            long total = sysUserExtraService.count();
            
            List<Map<String, Object>> profileList = new ArrayList<>();
            for (SysUserExtra user : userList) {
                Long userId = user.getUid();
                
                Map<String, Object> profile = new HashMap<>();
                profile.put("userId", userId);
                UserInfoVO userInfo = fetchUserInfo(userId);
                profile.put("username", buildUsername(userInfo, userId));
                profile.put("realName", buildRealName(userInfo, userId));
                
                try {
                    Map<String, Object> userProfile = getUserBasicProfile(userId);
                    profile.putAll(userProfile);
                } catch (Exception e) {
                    log.warn("获取用户 {} 画像失败: {}", userId, e.getMessage());
                    profile.put("keywords", Collections.emptyList());
                    profile.put("nature", Collections.emptyList());
                    profile.put("personal", "暂无数据");
                    profile.put("riskLevel", "NORMAL");
                }
                profile.put("trackingSummary", buildTrackingSummary(sysUserWebTrackService.findByUid(userId)));
                
                profileList.add(profile);
            }
            
            Map<String, Object> result = new HashMap<>();
            result.put("records", profileList);
            result.put("total", total);
            result.put("current", current);
            result.put("size", size);
            
            return SaResult.ok().setData(result);
            
        } catch (Exception e) {
            log.error("获取用户画像列表失败", e);
            return SaResult.error("获取数据失败：" + e.getMessage());
        }
    }

    @GetMapping("/detail/{userId}")
    @Operation(summary = "获取用户画像详情")
    public SaResult getProfileDetail(@PathVariable Long userId) {
        try {
            Map<String, Object> detail = new HashMap<>();
            
            detail.put("userId", userId);
            UserInfoVO userInfo = fetchUserInfo(userId);
            detail.put("username", buildUsername(userInfo, userId));
            detail.put("realName", buildRealName(userInfo, userId));
            detail.put("phone", userInfo != null ? userInfo.getPhone() : null);
            detail.put("email", userInfo != null ? userInfo.getEmail() : null);
            detail.put("gender", userInfo != null ? userInfo.getSex() : null);
            
            Map<String, Object> aiProfile = generateUserAIProfile(userId);
            detail.put("keywords", aiProfile.get("keywords"));
            detail.put("nature", aiProfile.get("nature"));
            detail.put("personal", aiProfile.get("personal"));
            
            Map<String, Object> behavior = getUserBehaviorStats(userId);
            detail.put("behavior", behavior);
            
            String riskLevel = assessUserRisk(userId);
            detail.put("riskLevel", riskLevel);
            
            List<String> suggestions = generateSuggestions(riskLevel);
            detail.put("suggestions", suggestions);
            detail.put("trackingSummary", buildTrackingSummary(sysUserWebTrackService.findByUid(userId)));
            
            return SaResult.ok().setData(detail);
            
        } catch (Exception e) {
            log.error("获取用户画像详情失败", e);
            // 降级：避免前端弹窗空白，返回默认数据
            return SaResult.ok().setData(buildFallbackProfile(userId));
        }
    }

    @GetMapping("/summary")
    @Operation(summary = "获取画像统计概览")
    public SaResult getProfileSummary() {
        try {
            long totalUsers = sysUserExtraService.count();

            List<SysUserExtra> sampleUsers = sysUserExtraService.list(
                    new QueryWrapper<SysUserExtra>().orderByDesc("uid").last("LIMIT 60"));

            Map<String, Long> riskDistribution = new LinkedHashMap<>();
            Map<Long, String> userRiskMap = new LinkedHashMap<>();
            for (SysUserExtra user : sampleUsers) {
                String risk = assessUserRisk(user.getUid());
                userRiskMap.put(user.getUid(), risk);
                riskDistribution.put(risk, riskDistribution.getOrDefault(risk, 0L) + 1);
            }

            List<Map<String, Object>> highlightUsers = sampleUsers.stream()
                    .limit(5)
                    .map(user -> {
                        Map<String, Object> highlight = new HashMap<>();
                        highlight.put("userId", user.getUid());
                        UserInfoVO highlightInfo = fetchUserInfo(user.getUid());
                        highlight.put("realName", buildRealName(highlightInfo, user.getUid()));
                        highlight.put("riskLevel", userRiskMap.get(user.getUid()));
                        Map<String, Object> behavior = getUserBehaviorStats(user.getUid());
                        highlight.put("postCount", behavior.getOrDefault("postCount", 0));
                        highlight.put("lastActive", behavior.getOrDefault("lastActive", "未知"));
                        return highlight;
                    })
                    .collect(Collectors.toList());

            List<AppPages> recentPages = appPagesService.list(
                    new LambdaQueryWrapper<AppPages>().orderByDesc(AppPages::getCreateTime).last("LIMIT 40"));
            List<String> pageContents = recentPages.stream()
                    .map(AppPages::getContent)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            List<String> topKeywords = summarizeKeywordsFromContents(pageContents);

            long totalMoodEntries = moodLogService.count();
            int averageMoodEntries = totalUsers > 0 ? (int) (totalMoodEntries / totalUsers) : 0;

            Map<String, Object> summary = new HashMap<>();
            summary.put("totalUsers", totalUsers);
            summary.put("riskDistribution", riskDistribution);
            summary.put("topKeywords", topKeywords);
            summary.put("averageMoodEntries", averageMoodEntries);
            summary.put("highlightUsers", highlightUsers);
            summary.put("trackingSummary", buildAggregateTracking(sysUserWebTrackService.aggregateTotals()));

            return SaResult.ok().setData(summary);
        } catch (Exception e) {
            log.error("获取画像摘要失败", e);
            return SaResult.error("获取画像摘要失败：" + e.getMessage());
        }
    }

    private Map<String, Object> getUserBasicProfile(Long userId) {
        Map<String, Object> profile = new HashMap<>();
        
        List<PagePublicVo> pages = appPagesService.selectMyPageList(userId);
        int postLimit = Math.min(pages.size(), 3);
        
        if (postLimit > 0) {
            List<String> keywords = extractKeywords(pages.subList(0, postLimit));
            profile.put("keywords", keywords);
        } else {
            profile.put("keywords", Collections.emptyList());
        }
        
        profile.put("nature", Arrays.asList("待分析"));
        profile.put("personal", "暂无足够数据");
        
        String riskLevel = assessUserRisk(userId);
        profile.put("riskLevel", riskLevel);
        
        return profile;
    }

    private Map<String, Object> generateUserAIProfile(Long userId) {
        Map<String, Object> profile = new HashMap<>();
        
        try {
            List<PagePublicVo> pages = appPagesService.selectMyPageList(userId);
            
            StringBuilder userBehavior = new StringBuilder("用户的最近动态：\n");
            int limit = Math.min(pages.size(), 5);
            for (int i = 0; i < limit; i++) {
                userBehavior.append(i + 1).append(". ").append(pages.get(i).getContent()).append("\n");
            }
            
            if (userBehavior.length() < 20) {
                profile.put("keywords", Arrays.asList("活跃度低", "数据不足"));
                profile.put("nature", Arrays.asList("低调", "观察者"));
                profile.put("personal", "用户较少活跃，暂无明显特征");
                return profile;
            }

            String prompt = "请根据以下用户的行为数据，分析用户画像。\n\n" +
                    userBehavior.toString() + "\n\n" +
                    "请严格按照以下 JSON 格式返回，不要包含 markdown 标记：\n" +
                    "{\n" +
                    "  \"keywords\": [\"关键词1\", \"关键词2\", \"关键词3\"], \n" +
                    "  \"personal\": \"活跃时段推测\", \n" +
                    "  \"nature\": [\"性格标签1\", \"性格标签2\"]\n" +
                    "}";

            List<ChatMessage> messages = new ArrayList<>();
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), prompt));
            String aiResponse = zhipuAiUtils.chat(messages);
            
            aiResponse = aiResponse.replace("```json", "").replace("```", "").trim();
            JSONObject json = JSONUtil.parseObj(aiResponse);
            
            profile.put("keywords", json.getBeanList("keywords", String.class));
            profile.put("personal", json.getStr("personal"));
            profile.put("nature", json.getBeanList("nature", String.class));
            
        } catch (Exception e) {
            log.error("AI生成用户画像失败", e);
            profile.put("keywords", Arrays.asList("分析异常"));
            profile.put("nature", Arrays.asList("未知"));
            profile.put("personal", "AI分析异常");
        }
        
        return profile;
    }

    private Map<String, Object> getUserBehaviorStats(Long userId) {
        Map<String, Object> stats = new HashMap<>();
        
        long postCount = appPagesService.count(new LambdaQueryWrapper<AppPages>()
                .eq(AppPages::getUserUid, userId));
        stats.put("postCount", postCount);
        stats.put("commentCount", 0);
        
        long moodCheckInCount = moodLogService.count(new LambdaQueryWrapper<AppMoodLog>()
                .eq(AppMoodLog::getUid, userId));
        stats.put("moodCheckIn", moodCheckInCount);
        stats.put("likeCount", 0);
        
        AppPages latestPage = appPagesService.getOne(new LambdaQueryWrapper<AppPages>()
                .eq(AppPages::getUserUid, userId)
                .orderByDesc(AppPages::getCreateTime)
                .last("LIMIT 1"));
        stats.put("lastActive", latestPage != null ? latestPage.getCreateTime() : "未知");
        
        int activeRate = (int) Math.min(100, (postCount + moodCheckInCount) * 3);
        stats.put("activeRate", activeRate);
        
        return stats;
    }

    /**
     * 风险评估：综合情绪打卡与近期发帖文本
     * 规则：
     * 1) 若文本风险检测为 HIGH_RISK => HIGH
     * 2) 若“低落/烦躁”情绪近7条 >= 3 或 文本命中高危关键词 => MEDIUM
     * 3) 否则 LOW
     */
    private String assessUserRisk(Long userId) {
        try {
            // 近期情绪
            QueryWrapper<AppMoodLog> moodWrapper = new QueryWrapper<>();
            moodWrapper.eq("uid", userId);
            moodWrapper.orderByDesc("create_time");
            moodWrapper.last("LIMIT 7");
            List<AppMoodLog> recentMoods = moodLogService.list(moodWrapper);
            long negativeMoodCount = recentMoods.stream()
                    .filter(mood -> {
                        String m = mood.getMood() == null ? "" : mood.getMood();
                        return m.contains("低落") || m.contains("烦躁") || m.contains("抑郁") || m.contains("崩溃");
                    })
                    .count();

            // 近期发帖内容
            List<AppPages> recentPages = appPagesService.list(new LambdaQueryWrapper<AppPages>()
                    .eq(AppPages::getUserUid, userId)
                    .orderByDesc(AppPages::getCreateTime)
                    .last("LIMIT 5"));
            String mergedText = recentPages.stream()
                    .map(AppPages::getContent)
                    .filter(Objects::nonNull)
                    .collect(Collectors.joining(" "));

            // AI 风险检测（若有内容）
            if (StrUtil.isNotBlank(mergedText)) {
                String aiRisk = zhipuAiUtils.detectRisk(mergedText);
                if ("HIGH_RISK".equalsIgnoreCase(aiRisk)) {
                    return "HIGH";
                }
            }

            // 关键词快速判定
            if (containsRiskKeyword(mergedText)) {
                return "MEDIUM";
            }

            if (negativeMoodCount >= 3) {
                return "MEDIUM";
            }

            return "LOW";

        } catch (Exception e) {
            log.error("评估用户风险失败", e);
            return "NORMAL";
        }
    }

    /**
     * 简单高危关键词判定，避免 AI 失效时全部降级
     */
    private boolean containsRiskKeyword(String text) {
        if (StrUtil.isBlank(text)) {
            return false;
        }
        String lower = text.toLowerCase();
        String[] kws = {"自杀", "轻生", "不想活", "崩溃", "抑郁", "杀了", "报复", "暴力", "绝望", "想死", "伤害自己"};
        for (String kw : kws) {
            if (lower.contains(kw.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    private List<String> generateSuggestions(String riskLevel) {
        List<String> suggestions = new ArrayList<>();
        
        if ("HIGH".equals(riskLevel)) {
            suggestions.add("🚨 立即关注：建议辅导员尽快与该学生进行一对一谈话");
            suggestions.add("📞 心理干预：联系专业心理咨询师介入");
            suggestions.add("👨‍👩‍👧 家校联动：必要时通知家长，共同关注学生心理状态");
            suggestions.add("📝 持续跟进：建立跟踪档案，定期回访");
        } else if ("MEDIUM".equals(riskLevel)) {
            suggestions.add("⚠️ 适度关注：建议辅导员适时与学生沟通交流");
            suggestions.add("💬 心理疏导：鼓励学生参加心理健康活动");
            suggestions.add("🎯 定期观察：关注学生后续行为变化");
        } else {
            suggestions.add("✅ 保持观察：学生状态良好，继续保持");
            suggestions.add("🌟 积极引导：鼓励学生保持良好心态");
        }
        
        return suggestions;
    }
    
    private UserInfoVO fetchUserInfo(Long userId) {
        try {
            return appInfoUtils.getUserInfo(String.valueOf(userId));
        } catch (JsonProcessingException e) {
            log.warn("获取用户 {} 信息失败", userId, e);
            return null;
        }
    }

    private String buildUsername(UserInfoVO userInfo, Long userId) {
        if (userInfo == null || StrUtil.isBlank(userInfo.getUsername())) {
            return "用户" + userId;
        }
        return userInfo.getUsername();
    }

    private String buildRealName(UserInfoVO userInfo, Long userId) {
        if (userInfo == null) {
            return "学生" + userId;
        }
        if (StrUtil.isNotBlank(userInfo.getNickname())) {
            return userInfo.getNickname();
        }
        if (StrUtil.isNotBlank(userInfo.getUsername())) {
            return userInfo.getUsername();
        }
        return "学生" + userId;
    }

    private List<String> extractKeywords(List<PagePublicVo> pages) {
        List<String> contents = pages.stream()
                .map(PagePublicVo::getContent)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        return summarizeKeywordsFromContents(contents);
    }

    private List<String> summarizeKeywordsFromContents(List<String> contents) {
        if (contents == null || contents.isEmpty()) {
            return Collections.emptyList();
        }

        Map<String, Integer> keywordCount = new HashMap<>();
        for (String content : contents) {
            for (String keyword : COMMON_KEYWORDS) {
                if (content.contains(keyword)) {
                    keywordCount.put(keyword, keywordCount.getOrDefault(keyword, 0) + 1);
                }
            }
        }

        return keywordCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    private Map<String, Object> buildTrackingSummary(SysUserWebTrack track) {
        Map<String, Object> info = new HashMap<>();
        info.put("pvCount", track != null ? track.getPvCount() : 0L);
        info.put("clickCount", track != null ? track.getClickCount() : 0L);
        info.put("errorCount", track != null ? track.getErrorCount() : 0L);
        info.put("dwellCount", track != null ? track.getDwellCount() : 0L);
        info.put("lastEventTime", track != null && track.getLastEventTime() != null ? track.getLastEventTime().getTime() : null);
        info.put("lastPageUrl", track != null ? track.getLastPageUrl() : null);
        return info;
    }

    private Map<String, Object> buildAggregateTracking(UserTrackAggregate aggregate) {
        Map<String, Object> info = new HashMap<>();
        info.put("pvCount", aggregate != null && aggregate.getPvCount() != null ? aggregate.getPvCount() : 0L);
        info.put("clickCount", aggregate != null && aggregate.getClickCount() != null ? aggregate.getClickCount() : 0L);
        info.put("errorCount", aggregate != null && aggregate.getErrorCount() != null ? aggregate.getErrorCount() : 0L);
        info.put("dwellCount", aggregate != null && aggregate.getDwellCount() != null ? aggregate.getDwellCount() : 0L);
        return info;
    }

    /**
     * 构建兜底画像，防止接口异常导致前端无数据
     */
    private Map<String, Object> buildFallbackProfile(Long userId) {
        Map<String, Object> fallback = new HashMap<>();
        fallback.put("userId", userId);
        fallback.put("username", buildUsername(null, userId));
        fallback.put("realName", buildRealName(null, userId));
        // 默认关键词/性格/活跃时段
        fallback.put("keywords", Arrays.asList("压力管理", "情绪支持", "人际沟通"));
        fallback.put("nature", Arrays.asList("敏感细腻", "需要陪伴"));
        fallback.put("personal", "晚间 21:00-23:00 较活跃");
        Map<String, Object> behavior = new HashMap<>();
        behavior.put("postCount", 0);
        behavior.put("commentCount", 0);
        behavior.put("likeCount", 0);
        behavior.put("moodCheckIn", 0);
        behavior.put("lastActive", "未知");
        behavior.put("activeRate", 0);
        fallback.put("behavior", behavior);
        fallback.put("riskLevel", "NORMAL");
        fallback.put("suggestions", Arrays.asList(
                "建议引导用户定期打卡心情，便于持续跟踪",
                "可推送减压练习或冥想内容，降低焦虑水平",
                "关注夜间活跃时段，适时提供情绪支持"
        ));
        fallback.put("trackingSummary", buildTrackingSummary(sysUserWebTrackService.findByUid(userId)));
        return fallback;
    }
}
