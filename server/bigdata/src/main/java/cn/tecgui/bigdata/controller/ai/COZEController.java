package cn.tecgui.bigdata.controller.ai;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionResponse;
import cn.tecgui.bigdata.entity.vo.ai.CityInfo;
import cn.tecgui.bigdata.entity.vo.ai.TitleContent;
import cn.tecgui.bigdata.utils.CozeClients;
import cn.tecgui.bigdata.utils.JwtUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai/coze")
public class COZEController {
    private final JwtUtil jwtUtil;
    @Resource
    private CozeClients cozeClients;
    
    private ObjectMapper objectMapper;

    @PostConstruct
    public void init() {
        this.objectMapper=new ObjectMapper();
    }

    public COZEController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * 处理城市天气相关的请求。
     * @return 返回工作流执行的结果。
     */
    @PostMapping("/city")
    public SaResult city() throws JsonProcessingException {
        WorkflowExecutionRequest request = new WorkflowExecutionRequest();
        Map<String,Object> params = new HashMap<>();
        params.put("city","蒙自市");
        request.setWorkflow_id("7444014930313445415");
        request.setParameters(params);
        WorkflowExecutionResponse response= cozeClients.workFlowRequest(request);
        CityInfo result=objectMapper.readValue(response.getData(),CityInfo.class);
        return SaResult.ok().setData(result);
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    static class TitleContentVO {
        private String title;
    }
    /**
     * 处理城市天气相关的请求。
     * @return 返回工作流执行的结果。
     */
    @PostMapping("/content")
    public SaResult content(@RequestBody TitleContentVO title) throws JsonProcessingException {
        WorkflowExecutionRequest request = new WorkflowExecutionRequest();
        Map<String,Object> params = new HashMap<>();
        params.put("title",title.getTitle());
        request.setWorkflow_id("7444174299097382951");
        request.setParameters(params);
        WorkflowExecutionResponse response= cozeClients.workFlowRequest(request);
        TitleContent result=objectMapper.readValue(response.getData(),TitleContent.class);
        return SaResult.ok().setData(result);
    }
}
