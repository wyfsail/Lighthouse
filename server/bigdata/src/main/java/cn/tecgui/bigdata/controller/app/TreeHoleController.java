package cn.tecgui.bigdata.controller.app;

import cn.dev33.satoken.annotation.SaCheckLogin;
import cn.dev33.satoken.annotation.SaIgnore;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.domain.app.AppTreeHole;
import cn.tecgui.bigdata.domain.app.AppTreeHoleReply;
import cn.tecgui.bigdata.service.app.AppTreeHoleReplyService;
import cn.tecgui.bigdata.service.app.AppTreeHoleService;
import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.zhipu.oapi.service.v4.model.ChatMessage;
import com.zhipu.oapi.service.v4.model.ChatMessageRole;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 树洞倾诉控制器
 */
@RestController
@RequestMapping("/app/tree-hole")
@Tag(name = "APP-树洞倾诉")
@RequiredArgsConstructor
@Slf4j
public class TreeHoleController {

    private final AppTreeHoleService treeHoleService;
    private final AppTreeHoleReplyService treeHoleReplyService;
    private final ZhipuAiUtils zhipuAiUtils;

    /**
     * 获取树洞列表
     */
    @GetMapping("/list")
    @Operation(summary = "获取树洞列表")
    @SaCheckLogin
    public SaResult list() {
        List<AppTreeHole> list = treeHoleService.list(
                new LambdaQueryWrapper<AppTreeHole>()
                        .eq(AppTreeHole::getDeleted, 0)
                        .orderByDesc(AppTreeHole::getCreateTime)
                        .last("LIMIT 50")
        );

        // 获取每个帖子的回复
        List<Map<String, Object>> result = list.stream().map(post -> {
            Map<String, Object> map = new HashMap<>();
            map.put("id", post.getId());
            map.put("content", post.getContent());
            map.put("type", post.getType());
            map.put("likes", post.getLikes());
            map.put("replyCount", post.getReplyCount());
            map.put("createTime", post.getCreateTime());
            map.put("status", post.getStatus());

            // 获取该帖子的回复列表
            List<AppTreeHoleReply> replies = treeHoleReplyService.list(
                    new LambdaQueryWrapper<AppTreeHoleReply>()
                            .eq(AppTreeHoleReply::getPostId, post.getId())
                            .eq(AppTreeHoleReply::getDeleted, 0)
                            .orderByAsc(AppTreeHoleReply::getCreateTime)
                            .last("LIMIT 3")
            );

            List<Map<String, Object>> replyList = replies.stream().map(reply -> {
                Map<String, Object> replyMap = new HashMap<>();
                replyMap.put("replier", reply.getReplier());
                replyMap.put("content", reply.getContent());
                replyMap.put("isAi", reply.getIsAi() == 1);
                replyMap.put("createTime", reply.getCreateTime());
                return replyMap;
            }).collect(Collectors.toList());

            map.put("replies", replyList);
            return map;
        }).collect(Collectors.toList());

        return SaResult.ok().setData(result);
    }

    /**
     * 发布树洞
     */
    @PostMapping("/publish")
    @Operation(summary = "发布树洞")
    @SaCheckLogin
    public SaResult publish(@RequestBody Map<String, String> params) {
        String content = params.get("content");
        String type = params.get("type");

        if (content == null || content.trim().isEmpty()) {
            return SaResult.error("内容不能为空");
        }

        AppTreeHole post = new AppTreeHole();
        post.setContent(content);
        post.setType(type != null ? type : "其他");
        post.setLikes(0);
        post.setReplyCount(0);
        post.setCreateTime(LocalDateTime.now());
        post.setUpdateTime(LocalDateTime.now());
        post.setDeleted(0);
        post.setStatus(isHighRisk(content) ? "WARNING" : "NORMAL");

        boolean saved = treeHoleService.save(post);

        if (saved) {
            // 异步调用AI生成关怀回复
            generateAiReply(post.getId(), content);
            return SaResult.ok("发布成功");
        } else {
            return SaResult.error("发布失败");
        }
    }

    /**
     * 简单风险识别：命中高危关键词则标记为 WARNING
     * 后续可替换为模型/规则引擎
     */
    private boolean isHighRisk(String content) {
        if (content == null) {
            return false;
        }
        String text = content.toLowerCase();
        String[] keywords = {
                "自杀", "结束生命", "不想活", "轻生", "绝望", "崩溃",
                "杀了他", "报复", "血债", "毁掉", "炸", "恐吓",
                "杀人", "我撑不住", "要死", "抑郁", "我要放弃"
        };
        for (String kw : keywords) {
            if (text.contains(kw.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 异步生成AI关怀回复
     */
    @Async
    public void generateAiReply(Long postId, String content) {
        try {
            // 等待一小段时间，让发布操作完成
            Thread.sleep(1000);

            // 构建AI提示词
            List<ChatMessage> messages = new ArrayList<>();
            messages.add(new ChatMessage(ChatMessageRole.SYSTEM.value(),
                    "你是一个富有同理心和温暖的心理陪伴助手，名叫\"心语\"。" +
                            "用户在树洞里匿名倾诉了自己的心事，请给予真诚、温暖、有帮助的回复。" +
                            "回复要简短（50-100字），充满关怀和支持，避免说教。"));
            messages.add(new ChatMessage(ChatMessageRole.USER.value(), content));

            String aiResponse = zhipuAiUtils.chatPsychologist(messages);

            // 保存AI回复
            AppTreeHoleReply reply = new AppTreeHoleReply();
            reply.setPostId(postId);
            reply.setReplier("心语AI助手");
            reply.setContent(aiResponse);
            reply.setIsAi(1);
            reply.setCreateTime(LocalDateTime.now());
            reply.setDeleted(0);

            treeHoleReplyService.save(reply);

            // 更新帖子回复数
            AppTreeHole post = treeHoleService.getById(postId);
            if (post != null) {
                post.setReplyCount((post.getReplyCount() != null ? post.getReplyCount() : 0) + 1);
                treeHoleService.updateById(post);
            }

            log.info("AI回复生成成功，帖子ID: {}", postId);
        } catch (Exception e) {
            log.error("生成AI回复失败，帖子ID: {}", postId, e);
        }
    }

    /**
     * 获取每日鸡汤
     */
    @GetMapping("/daily-soup")
    @Operation(summary = "获取每日鸡汤")
    @SaIgnore
    public SaResult getDailySoup() {
        String[] soups = {
                "生活原本沉闷，但跑起来就有风。",
                "你要悄悄拔尖，然后惊艳所有人。",
                "星光不问赶路人，时光不负有心人。",
                "愿你所得皆所期，所失亦无碍。",
                "但愿日子清净，抬头遇见的都是柔情。",
                "山河远阔，人间烟火，无一是你，无一不是你。",
                "慢慢来，谁还没有一个努力的过程。",
                "做自己的太阳，无需凭借谁的光。"
        };

        int index = LocalDateTime.now().getDayOfYear() % soups.length;
        return SaResult.ok().setData(soups[index]);
    }

    /**
     * 点赞帖子
     */
    @PostMapping("/like/{id}")
    @Operation(summary = "点赞帖子")
    @SaCheckLogin
    public SaResult like(@PathVariable Long id) {
        AppTreeHole post = treeHoleService.getById(id);
        if (post == null) {
            return SaResult.error("帖子不存在");
        }

        post.setLikes((post.getLikes() != null ? post.getLikes() : 0) + 1);
        treeHoleService.updateById(post);

        return SaResult.ok("点赞成功");
    }
}



