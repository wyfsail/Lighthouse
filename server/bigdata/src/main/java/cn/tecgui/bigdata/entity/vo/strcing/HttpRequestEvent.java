package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
public class HttpRequestEvent extends EventInfo {
    @JsonProperty("requestUrl")
    private String requestUrl;

    @JsonProperty("requestMethod")
    private String requestMethod;

    @JsonProperty("requestType")
    private String requestType;

    @JsonProperty("responseStatus")
    private int responseStatus;

    @JsonProperty("duration")
    private Double duration; // 可能为空

    @JsonProperty("params")
    private Map<String, Object> params;

    @JsonProperty("triggerTime")
    private long triggerTime;

    @JsonProperty("errMessage")
    private String errMessage; // 可能为空

    @JsonProperty("recordscreen")
    private String recordscreen; // 可能为空
}
