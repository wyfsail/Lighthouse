package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
public class ClickEvent  extends EventInfo {
    @JsonProperty("title")
    private String title;

    @JsonProperty("params")
    private Map<String, Object> params;

    @JsonProperty("elementPath")
    private String elementPath;

    @JsonProperty("triggerTime")
    private long triggerTime;

    @JsonProperty("x")
    private int x;

    @JsonProperty("y")
    private int y;
}
