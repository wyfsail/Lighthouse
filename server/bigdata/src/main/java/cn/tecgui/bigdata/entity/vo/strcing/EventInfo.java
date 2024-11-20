package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.Data;

@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@JsonSubTypes({
        @JsonSubTypes.Type(value = ResourcePerformanceEvent.class),
        @JsonSubTypes.Type(value = PagePerformanceEvent.class),
        @JsonSubTypes.Type(value = ClickEvent.class),
        @JsonSubTypes.Type(value = PageViewEvent.class),
        @JsonSubTypes.Type(value = IntersectionEvent.class),
        @JsonSubTypes.Type(value = ErrorEvent.class),
        @JsonSubTypes.Type(value = HttpRequestEvent.class),
        @JsonSubTypes.Type(value = PageViewTimeEvent.class)
})
@JsonDeserialize(using = CustomEventDeserializer.class)
@Data
public abstract class EventInfo {
    private String eventType;
    private String eventId;
    private long sendTime;
}