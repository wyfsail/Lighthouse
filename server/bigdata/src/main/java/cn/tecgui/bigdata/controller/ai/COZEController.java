package cn.tecgui.bigdata.controller.ai;

import cn.dev33.satoken.util.SaResult;
import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionResponse;
import cn.tecgui.bigdata.utils.CozeClients;
import cn.tecgui.bigdata.utils.JwtUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ai/coze")
public class COZEController {
    private final JwtUtil jwtUtil;
    @Resource
    private CozeClients cozeClients;

    public COZEController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    /**
     * 处理城市天气相关的请求。
     * @return 返回工作流执行的结果。
     */
    @PostMapping("/city")
    public SaResult city() {
        WorkflowExecutionRequest request = new WorkflowExecutionRequest();
        Map<String,Object> params = new HashMap<>();
        params.put("city","蒙自市");
        request.setWorkflow_id("7444014930313445415");
        request.setParameters(params);
        WorkflowExecutionResponse response= cozeClients.workFlowRequest(request);
        return SaResult.ok().setData(response.getData());
    }
}
