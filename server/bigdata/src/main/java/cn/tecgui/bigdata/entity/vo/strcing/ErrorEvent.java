package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
public class ErrorEvent extends EventInfo {

    @JsonProperty("errMessage")
    private String errMessage;

    @JsonProperty("errStack")
    private String errStack;

    @JsonProperty("line")
    private int line;

    @JsonProperty("col")
    private int col;

    @JsonProperty("recordscreen")
    private String recordscreen;

    @JsonProperty("params")
    private Map<String, Object> params;

    @JsonProperty("triggerTime")
    private long triggerTime;
}
