package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
public class IntersectionEvent extends EventInfo {
    @JsonProperty("target")
    private String target; // 根据您的描述，这个字段是无效参数，可以保留或省略

    @JsonProperty("threshold")
    private double threshold;

    @JsonProperty("params")
    private Map<String, Object> params;

    @JsonProperty("observeTime")
    private long observeTime;

    @JsonProperty("showTime")
    private long showTime;

    @JsonProperty("showEndTime")
    private long showEndTime;

    @JsonProperty("triggerPageUrl")
    private String triggerPageUrl;
}
