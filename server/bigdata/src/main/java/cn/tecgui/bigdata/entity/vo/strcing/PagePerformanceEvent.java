package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
public class PagePerformanceEvent extends EventInfo {
    @JsonProperty("appcache")
    private double appcache;

    @JsonProperty("dom")
    private double dom;

    @JsonProperty("dns")
    private double dns;

    @JsonProperty("firstbyte")
    private double firstbyte;

    @JsonProperty("fmp")
    private double fmp;

    @JsonProperty("loadon")
    private double loadon;

    @JsonProperty("ready")
    private double ready;

    @JsonProperty("res")
    private double res;

    @JsonProperty("ssllink")
    private double ssllink;

    @JsonProperty("tcp")
    private double tcp;

    @JsonProperty("trans")
    private double trans;

    @JsonProperty("ttfb")
    private double ttfb;

    @JsonProperty("tti")
    private double tti;

    @JsonProperty("redirect")
    private double redirect;

    @JsonProperty("unloadTime")
    private double unloadTime;

    @JsonProperty("triggerPageUrl")
    private String triggerPageUrl;
}
