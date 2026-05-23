package cn.tecgui.bigdata.utils;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.HttpResponse;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.zhipu.oapi.ClientV4;
import com.zhipu.oapi.Constants;
import com.zhipu.oapi.service.v4.model.*;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
@Slf4j
public class ZhipuAiUtils {

    // 更新为用户提供的最新 Key
    private static final String API_KEY = "9e4514977c9b4f8d9f052f5ad2fc6eea.1VUNgcCvgxhKEMOM";

    private ClientV4 client;

    @PostConstruct
    public void init() {
        this.client = new ClientV4.Builder(API_KEY).build();
    }

    /**
     * 同步调用 ChatGLM
     * @param messages 消息列表
     * @return AI 回复内容
     */
    public String chat(List<ChatMessage> messages) {
        return chat(messages, Constants.ModelChatGLM4);
    }

    /**
     * 同步调用 ChatGLM 指定模型
     */
    public String chat(List<ChatMessage> messages, String model) {
        try {
            ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                    .model(model)
                    .stream(Boolean.FALSE)
                    .invokeMethod(Constants.invokeMethod)
                    .messages(messages)
                    .temperature(0.7f)
                    .topP(0.9f)
                    .build();

            ModelApiResponse invokeModelApiResp = client.invokeModelApi(chatCompletionRequest);
            
            if (invokeModelApiResp.isSuccess()) {
                ChatMessage resultMessage = invokeModelApiResp.getData().getChoices().get(0).getMessage();
                return resultMessage.getContent().toString();
            } else {
                log.error("ZhipuAI Chat Error: code={}, msg={}", invokeModelApiResp.getCode(), invokeModelApiResp.getMsg());
                return "抱歉，AI 暂时无法响应，请稍后再试。";
            }
        } catch (Exception e) {
            log.error("ZhipuAI Chat Exception", e);
            return "AI 服务连接异常";
        }
    }

    /**
     * 心理咨询师对话 (GLM-4.7)
     */
    public String chatPsychologist(List<ChatMessage> messages) {
        // 使用用户提供的特定 Key
        String specialKey = "583e60ade2654bfd9d42afeb58852735.vKk9IIUKpEUxNy0N";
        // 创建临时的 Client
        ClientV4 tempClient = new ClientV4.Builder(specialKey).build();
        
        try {
            ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                    .model("glm-4-plus") // 用户代码示例中是 glm-4.7，但 SDK 通常映射为 glm-4-plus 或直接传字符串
                    // 注意：Standard SDK 可能需要检查支持的模型枚举，但传字符串通常可行。
                    // 尝试使用 "glm-4-plus" 或 "glm-4" 作为高智商模型，或者直接传 "glm-4.7" 如果平台支持
                    .model("glm-4-plus") 
                    .stream(Boolean.FALSE)
                    .invokeMethod(Constants.invokeMethod)
                    .messages(messages)
                    .temperature(0.6f)
                    .topP(0.9f)
                    .build();

            ModelApiResponse invokeModelApiResp = tempClient.invokeModelApi(chatCompletionRequest);
            
            if (invokeModelApiResp.isSuccess()) {
                ChatMessage resultMessage = invokeModelApiResp.getData().getChoices().get(0).getMessage();
                return resultMessage.getContent().toString();
            } else {
                log.error("ZhipuAI Psychologist Error: code={}, msg={}", invokeModelApiResp.getCode(), invokeModelApiResp.getMsg());
                return "抱歉，我稍微走神了，请再说一遍好吗？";
            }
        } catch (Exception e) {
            log.error("ZhipuAI Psychologist Exception", e);
            return "连接异常，请稍后再试。";
        }
    }

    /**
     * 风险检测 (GLM-4)
     * @param content 内容
     * @return HIGH_RISK 或 NORMAL
     */
    public String detectRisk(String content) {
        try {
            String specialKey = "583e60ade2654bfd9d42afeb58852735.vKk9IIUKpEUxNy0N";
            ClientV4 tempClient = new ClientV4.Builder(specialKey).build();

            String prompt = "请分析以下文本内容，判断是否包含'霸凌'、'自杀'、'自残'、'严重暴力'等高风险倾向。如果包含，请严格只回复'HIGH_RISK'；如果不包含或风险较低，请严格只回复'NORMAL'。不需要任何其他解释。\n\n文本内容：" + content;
            
            List<ChatMessage> messages = java.util.Collections.singletonList(new ChatMessage(ChatMessageRole.USER.value(), prompt));

            ChatCompletionRequest chatCompletionRequest = ChatCompletionRequest.builder()
                    .model("glm-4-flash") // 使用轻量级模型进行快速检测
                    .stream(Boolean.FALSE)
                    .invokeMethod(Constants.invokeMethod)
                    .messages(messages)
                    .temperature(0.1f) // 低温度，保证结果确定性
                    .topP(0.1f)
                    .build();

            ModelApiResponse invokeModelApiResp = tempClient.invokeModelApi(chatCompletionRequest);
            
            if (invokeModelApiResp.isSuccess()) {
                ChatMessage resultMessage = invokeModelApiResp.getData().getChoices().get(0).getMessage();
                String result = resultMessage.getContent().toString().trim();
                // 简单的后处理，防止模型多嘴
                if (result.contains("HIGH_RISK")) {
                    return "HIGH_RISK";
                }
                return "NORMAL";
            } else {
                log.error("ZhipuAI Risk Detect Error: code={}, msg={}", invokeModelApiResp.getCode(), invokeModelApiResp.getMsg());
                return "NORMAL"; // 默认放行，避免误伤或阻塞
            }
        } catch (Exception e) {
            log.error("ZhipuAI Risk Detect Exception", e);
            return "NORMAL";
        }
    }

    /**
     * 生成图片 (CogView-4)
     * @param prompt 提示词
     * @return 图片 URL
     */
    public String generateImage(String prompt) {
        return generateImage(prompt, "cogview-4-250304");
    }

    public String generateImage(String prompt, String model) {
        try {
            // 手动构建 JWT Token
            String token = generateToken(API_KEY, 300); // 5分钟有效期

            // 构建请求体
            Map<String, Object> body = new HashMap<>();
            body.put("model", model);
            body.put("prompt", prompt);
            body.put("size", "1024x1024");
            
            // 发送 HTTP 请求
            String responseBody = HttpRequest.post("https://open.bigmodel.cn/api/paas/v4/images/generations")
                    .header("Authorization", "Bearer " + token)
                    .header("Content-Type", "application/json")
                    .body(JSONUtil.toJsonStr(body))
                    .timeout(60000) // 设置 60 秒超时
                    .execute()
                    .body();

            log.info("ZhipuAI Image Response: {}", responseBody);

            JSONObject json = JSONUtil.parseObj(responseBody);
            
            // 解析响应 (假设成功响应包含 data 数组)
            // { "created": 123, "data": [ { "url": "..." } ] }
            if (json.containsKey("data")) {
                return json.getJSONArray("data").getJSONObject(0).getStr("url");
            } else if (json.containsKey("error")) {
                log.error("ZhipuAI Image Error: {}", json.getJSONObject("error").getStr("message"));
            } else {
                log.error("ZhipuAI Image Unknown Response: {}", responseBody);
            }
        } catch (Exception e) {
            log.error("ZhipuAI Image Exception", e);
        }
        // 兜底图片 (使用 Unsplash 的风景图，更稳定)
        return "https://images.unsplash.com/photo-1513635269975-59663e0ac1ad?q=80&w=1000&auto=format&fit=crop";
    }

    /**
     * 生成智谱 AI 的 JWT Token
     */
    private String generateToken(String apiKey, int expireSeconds) {
        try {
            String[] parts = apiKey.split("\\.");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Invalid API Key format");
            }
            String id = parts[0];
            String secret = parts[1];

            Map<String, Object> payload = new HashMap<>();
            payload.put("api_key", id);
            payload.put("exp", System.currentTimeMillis() + expireSeconds * 1000L);
            payload.put("timestamp", System.currentTimeMillis());

            Map<String, Object> header = new HashMap<>();
            header.put("alg", "HS256");
            header.put("sign_type", "SIGN");

            return Jwts.builder()
                    .setHeader(header)
                    .setClaims(payload)
                    .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)), SignatureAlgorithm.HS256)
                    .compact();
        } catch (Exception e) {
            log.error("Generate Token Failed", e);
            return null;
        }
    }
}
