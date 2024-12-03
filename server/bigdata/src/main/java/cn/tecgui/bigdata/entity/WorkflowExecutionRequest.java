package cn.tecgui.bigdata.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowExecutionRequest {
    private String workflow_id;
    private Map<String, Object> parameters;
    private String botId;
    private Map<String, String> ext;
    private Boolean isAsync;
    private String appId;
}
