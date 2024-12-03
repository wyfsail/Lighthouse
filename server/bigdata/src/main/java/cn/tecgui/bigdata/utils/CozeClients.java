package cn.tecgui.bigdata.utils;

import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionResponse;
import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

public interface CozeClients {
    @Post(value = "https://api.coze.cn/v1/workflow/run",
            headers = {"Authorization:Bearer pat_YJftpLZqU3BulQkfb85jdPnRTZb81epsnxfRMkkRw6MbB2wCjgJBJA6HtIaO8QFr",
            "Content-Type:application/json"})
    WorkflowExecutionResponse workFlowRequest(@JSONBody WorkflowExecutionRequest workflowExecutionRequest);
}
