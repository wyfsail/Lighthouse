package cn.tecgui.bigdata.utils;

import cn.tecgui.bigdata.entity.CozeChatBotResponse;
import cn.tecgui.bigdata.entity.CozeChatRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionRequest;
import cn.tecgui.bigdata.entity.WorkflowExecutionResponse;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Var;

import java.util.Map;

public interface CozeClients {
    @Post(value = "https://api.coze.cn/v1/workflow/run",
            headers = {"Authorization:Bearer pat_cvhs5roja6VUXwdxBE29lhpQ924ZX4lAtcpIkgG9IopT5Tcghfpgoj5mTPvtBC6D",
                    "Content-Type:application/json"})
    WorkflowExecutionResponse workFlowRequest(@JSONBody WorkflowExecutionRequest workflowExecutionRequest);
    
    @Post(value = "https://api.coze.cn/api/permission/oauth2/token",headers = {
            "Authorization:Bearer ${jwt}",
            "Content-Type:application/json"})
    CozeChatBotResponse oauthToken(@Var("jwt") String jwt,@JSONBody CozeChatRequest cozeChatRequest);
}
