package cn.tecgui.bigdata.utils;

import cn.tecgui.bigdata.entity.bo.DouBaoRequestBO;
import cn.tecgui.bigdata.entity.bo.DouBaoResponse;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;

public interface DouBaoClient {
    @Post(value = "https://ark.cn-beijing.volces.com/api/v3/chat/completions",
            headers = {"Authorization:Bearer ${DOUBAO_API_KEY}",
                    "Content-Type:application/json"})
    DouBaoResponse getDouBaoResponse(@JSONBody DouBaoRequestBO douBaoBO);
}
