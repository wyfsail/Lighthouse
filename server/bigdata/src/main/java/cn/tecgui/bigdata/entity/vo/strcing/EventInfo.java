package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Data;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "eventType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = ResourcePerformanceEvent.class, name = "performance"),
        @JsonSubTypes.Type(value = PagePerformanceEvent.class, name = "performance"),
        @JsonSubTypes.Type(value = ClickEvent.class, name = "click"),
        @JsonSubTypes.Type(value = PageViewEvent.class, name = "pv"),
        @JsonSubTypes.Type(value = IntersectionEvent.class, name = "intersection"),
        @JsonSubTypes.Type(value = ErrorEvent.class, name = "error"),
        @JsonSubTypes.Type(value = HttpRequestEvent.class, name = "performance"),
        @JsonSubTypes.Type(value = PageViewTimeEvent.class, name = "pv-duration")
})
@JsonDeserialize(using = CustomEventDeserializer.class)
@Data
public abstract class EventInfo {
    private String eventType;
    private String eventId;
    private long sendTime;
}