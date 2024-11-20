package cn.tecgui.bigdata.domain.mongo;

import cn.tecgui.bigdata.entity.vo.strcing.WebEventInfo;
import com.alibaba.fastjson.JSONObject;
import com.anwen.mongo.annotation.ID;
import com.anwen.mongo.enums.IdTypeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WebLog {
    @ID(type = IdTypeEnum.ASSIGN_ULID)
    private String id;
    private String baseInfo;
    private String eventInfo;
    
    public WebLog(WebEventInfo data) {
        this.baseInfo = JSONObject.toJSONString(data.getBaseInfo());
        this.eventInfo = JSONObject.toJSONString(data.getEventInfo());
    }
}
