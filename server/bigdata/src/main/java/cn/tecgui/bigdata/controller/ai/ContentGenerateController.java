package cn.tecgui.bigdata.controller.ai;

import cn.dev33.satoken.util.SaResult;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import cn.tecgui.bigdata.entity.dto.ContentRequestDTO;
import cn.tecgui.bigdata.utils.ZhipuAiUtils;
import com.zhipu.oapi.service.v4.model.ChatMessage;
import com.zhipu.oapi.service.v4.model.ChatMessageRole;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 负责处理移动端编辑器 AI 内容生成相关的接口。
 */
@RestController
@RequestMapping("/ai/generate")
@Tag(name = "AI - 内容生成")
@Slf4j
@RequiredArgsConstructor
public class ContentGenerateController {

    private static final int TITLE_COUNT = 5;
    private static final String SYSTEM_PROMPT = "你是一名精通中文短内容创作的 AI 助手，" +
            "负责根据用户提供的原始内容生成标题、润色文本或扩写段落。";

    private final ZhipuAiUtils zhipuAiUtils;

    @Operation(summary = "生成多个候选标题")
    @PostMapping("/title/multiple")
    public SaResult generateMultipleTitles(@RequestBody ContentRequestDTO request) {
        String content = StrUtil.trimToEmpty(request.getContent());
        if (StrUtil.isBlank(content)) {
            return SaResult.error("请输入至少一段文本内容");
        }

        List<ChatMessage> messages = buildMessages(buildTitlePrompt(content));
        String aiResponse = zhipuAiUtils.chat(messages);
        List<String> titles = parseTitleList(aiResponse);

        if (titles.isEmpty()) {
            log.warn("AI 未返回标题内容，原始返回：{}", aiResponse);
            return SaResult.error("AI 未能生成标题，请稍后再试");
        }

        return SaResult.ok().setData(limitTitles(titles));
    }

    @Operation(summary = "润色内容")
    @PostMapping("/polish/content")
    public SaResult polishContent(@RequestBody ContentRequestDTO request) {
        String content = StrUtil.trimToEmpty(request.getContent());
        if (StrUtil.isBlank(content)) {
            return SaResult.error("请输入至少一段文本内容");
        }

        List<ChatMessage> messages = buildMessages(buildPolishPrompt(content));
        String aiResponse = zhipuAiUtils.chat(messages);
        String polished = normalize(aiResponse);

        if (StrUtil.isBlank(polished)) {
            log.warn("AI 润色未返回结果，原始返回：{}", aiResponse);
            return SaResult.error("AI 未能润色内容，请稍后再试");
        }

        Map<String, String> data = new HashMap<>();
        data.put("original", content);
        data.put("polished", polished);
        return SaResult.ok().setData(data);
    }

    @Operation(summary = "扩写内容")
    @PostMapping("/expand/content")
    public SaResult expandContent(@RequestBody ContentRequestDTO request) {
        String content = StrUtil.trimToEmpty(request.getContent());
        if (StrUtil.isBlank(content)) {
            return SaResult.error("请输入至少一段文本内容");
        }

        List<ChatMessage> messages = buildMessages(buildExpandPrompt(content));
        String aiResponse = zhipuAiUtils.chat(messages);
        String expanded = normalize(aiResponse);

        if (StrUtil.isBlank(expanded)) {
            log.warn("AI 扩写未返回结果，原始返回：{}", aiResponse);
            return SaResult.error("AI 未能扩写内容，请稍后再试");
        }

        Map<String, String> data = new HashMap<>();
        data.put("original", content);
        data.put("expanded", expanded);
        return SaResult.ok().setData(data);
    }

    private List<ChatMessage> buildMessages(String prompt) {
        return Arrays.asList(
                new ChatMessage(ChatMessageRole.SYSTEM.value(), SYSTEM_PROMPT),
                new ChatMessage(ChatMessageRole.USER.value(), prompt)
        );
    }

    private String buildTitlePrompt(String content) {
        return String.format(
                "请根据下面的内容生成 %d 个风格各异、简洁吸睛的中文标题，单个标题不超过 20 个字。\n" +
                "请严格只返回 JSON 数组，例如：\n" +
                "[\"标题一\",\"标题二\",\"标题三\"]\n" +
                "\n" +
                "内容：\n" +
                "%s",
                TITLE_COUNT, content);
    }

    private String buildPolishPrompt(String content) {
        return String.format(
                "请将下面的中文段落润色为更优美流畅的表达，保持原意，不要添加新观点或额外解释。\n" +
                "只返回润色后的文本，不需要 Markdown 或标号。\n" +
                "\n" +
                "原文：\n" +
                "%s",
                content);
    }

    private String buildExpandPrompt(String content) {
        return String.format(
                "请将下面的内容扩写为一段更具有细节、长度约为原文的 1.5 至 2 倍的中文段落。\n" +
                "可补充场景、情绪或细节，保持语气一致。只返回扩写后的文本。\n" +
                "\n" +
                "原文：\n" +
                "%s",
                content);
    }

    private List<String> parseTitleList(String aiResponse) {
        String cleaned = normalize(aiResponse);
        if (StrUtil.isBlank(cleaned)) {
            return Collections.emptyList();
        }

        List<String> result = new ArrayList<>();
        try {
            JSONArray array = JSONUtil.parseArray(cleaned);
            for (int i = 0; i < array.size(); i++) {
                String value = StrUtil.trimToEmpty(array.getStr(i));
                if (StrUtil.isNotBlank(value)) {
                    result.add(value);
                }
            }
            if (!result.isEmpty()) {
                return result;
            }
        } catch (Exception e) {
            log.debug("解析标题 JSON 失败，尝试用换行分隔", e);
        }

        for (String line : cleaned.split("[\\r\\n]+")) {
            String trimmed = stripPrefix(line);
            if (StrUtil.isNotBlank(trimmed)) {
                result.add(trimmed);
            }
        }

        return result;
    }

    private String normalize(String text) {
        if (StrUtil.isBlank(text)) {
            return "";
        }

        return text.replaceAll("```[\\s\\S]*?```", "").trim();
    }

    private String stripPrefix(String line) {
        return line.replaceFirst("^[\\d\\s\\.\\-\\)\\、]+", "").trim();
    }

    private List<String> limitTitles(List<String> titles) {
        if (titles.size() <= TITLE_COUNT) {
            return new ArrayList<>(titles);
        }
        return new ArrayList<>(titles.subList(0, TITLE_COUNT));
    }
}

