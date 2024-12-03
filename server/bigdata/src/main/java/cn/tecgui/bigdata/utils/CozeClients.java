package cn.tecgui.bigdata.utils;

import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import com.dtflys.forest.annotation.Body;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Request;

public interface CozeClients {
    @Post(value = "https://api.coze.cn/v1/workflow/run",
            headers = {"Authorization:Bearer pat_YJftpLZqU3BulQkfb85jdPnRTZb81epsnxfRMkkRw6MbB2wCjgJBJA6HtIaO8QFr",
            "Content-Type:application/json"})
    String workFlowRequest(@Body WorkflowExecutionRequest workflowExecutionRequest);
}
