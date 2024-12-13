package cn.tecgui.bigdata.controller.ai;

import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import cn.hutool.json.JSONString;
import cn.tecgui.bigdata.entity.CozeChatBotResponse;
import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionResponse;
import cn.tecgui.bigdata.entity.bo.UserBullyingBO;
import cn.tecgui.bigdata.entity.bo.UserTagBO;
import cn.tecgui.bigdata.utils.CozeClients;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai/data")
@Tag(name = "AI - 模型接口")
public class DataController {

    @Value("${flask.url}")
    private String flaskUrl;

    private final RestTemplate restTemplate;

    private final CozeClients cozeClients;

    public DataController(RestTemplate restTemplate, CozeClients cozeClients) {
        this.restTemplate = restTemplate;
        this.cozeClients = cozeClients;
    }

    @Operation(summary = "用户画像")
    @GetMapping("/user")
    public SaResult getData() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("uid", StpUtil.getLoginIdAsLong());
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(params, headers);
            UserTagBO flaskResult = restTemplate.postForObject(flaskUrl + "/user", entity, UserTagBO.class);
            assert flaskResult != null;
            WorkflowExecutionRequest request = new WorkflowExecutionRequest();
            Map<String, Object> param = new HashMap<>();
            param.put("keywords",flaskResult.getKeywords());
            request.setWorkflow_id("7447784096857636904");
            request.setParameters(param);
            WorkflowExecutionResponse response = cozeClients.workFlowRequest(request);
            ObjectMapper objectMapper = new ObjectMapper();
            Map<String, Object> result =objectMapper.readValue(response.getData(), Map.class);
            String data=JSON.toJSONString(result.get("result"));
            flaskResult.setNature(JSON.parseArray(data));
            return SaResult.ok().setData(flaskResult);
        } catch (Exception e) {
            e.printStackTrace();
            return SaResult.error();
        }
    }

    @Operation(summary = "霸凌预测")
    @GetMapping("/bullying")
    public SaResult bullying() {
        try {
            Map<String, Object> params = new HashMap<>();
            params.put("uid", StpUtil.getLoginIdAsLong());
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(params, headers);
            UserBullyingBO flaskResult = restTemplate.postForObject(flaskUrl + "/predict", entity, UserBullyingBO.class);
            assert flaskResult != null;
            return SaResult.ok().setData(flaskResult);
        } catch (Exception e) {
            e.printStackTrace();
            return SaResult.error();
        }
    }
}
