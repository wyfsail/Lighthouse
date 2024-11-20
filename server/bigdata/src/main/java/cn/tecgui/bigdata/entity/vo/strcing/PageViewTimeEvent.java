package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class PageViewTimeEvent extends EventInfo {
    @JsonProperty("triggerPageUrl")
    private String triggerPageUrl;

    @JsonProperty("referer")
    private String referer;

    @JsonProperty("title")
    private String title;

    @JsonProperty("durationTime")
    private long durationTime;

    @JsonProperty("triggerTime")
    private long triggerTime;

    @JsonProperty("action")
    private String action;
}
