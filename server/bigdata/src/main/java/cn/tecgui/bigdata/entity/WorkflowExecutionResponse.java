package cn.tecgui.bigdata.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkflowExecutionResponse {
    private Integer code;
    private String msg;
    private String data;
    private String debugUrl;
    private String executeId;
    private Integer token; // 预留字段，无需关注。
    private String cost;  // 预留字段，无需关注。
}
