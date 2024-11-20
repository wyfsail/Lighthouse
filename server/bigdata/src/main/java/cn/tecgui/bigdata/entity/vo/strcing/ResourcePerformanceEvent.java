package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class ResourcePerformanceEvent extends EventInfo {
    @JsonProperty("requestUrl")
    private String requestUrl;

    @JsonProperty("initiatorType")
    private String initiatorType;

    @JsonProperty("transferSize")
    private int transferSize;

    @JsonProperty("encodedBodySize")
    private int encodedBodySize;

    @JsonProperty("decodedBodySize")
    private int decodedBodySize;

    @JsonProperty("duration")
    private double duration;

    @JsonProperty("redirectStart")
    private double redirectStart;

    @JsonProperty("redirectEnd")
    private double redirectEnd;

    @JsonProperty("startTime")
    private double startTime;

    @JsonProperty("fetchStart")
    private double fetchStart;

    @JsonProperty("domainLookupStart")
    private double domainLookupStart;

    @JsonProperty("domainLookupEnd")
    private double domainLookupEnd;

    @JsonProperty("connectStart")
    private double connectStart;

    @JsonProperty("connectEnd")
    private double connectEnd;

    @JsonProperty("requestStart")
    private double requestStart;

    @JsonProperty("responseStart")
    private double responseStart;

    @JsonProperty("responseEnd")
    private double responseEnd;

    @JsonProperty("triggerTime")
    private long triggerTime;

    @JsonProperty("triggerPageUrl")
    private String triggerPageUrl;
}