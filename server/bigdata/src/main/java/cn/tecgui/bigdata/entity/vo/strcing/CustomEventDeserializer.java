package cn.tecgui.bigdata.entity.vo.strcing;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

public class CustomEventDeserializer extends JsonDeserializer<EventInfo> {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public EventInfo deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
        JsonNode node = p.getCodec().readTree(p);


        String eventType = node.get("eventType").asText();
        String eventId = node.get("eventId").asText();

        if (eventType == null || eventId == null) {
            throw new IllegalArgumentException("Missing required fields: eventType or eventId");
        }

        switch (eventType) {
            case "performance":
                if ("resource".equals(eventId)) {
                    return objectMapper.treeToValue(node, ResourcePerformanceEvent.class);
                } else if ("page".equals(eventId)) {
                    return objectMapper.treeToValue(node, PagePerformanceEvent.class);
                } else if ("server".equals(eventId)) {
                    return objectMapper.treeToValue(node, HttpRequestEvent.class);
                }
                break;
            case "click":
                return objectMapper.treeToValue(node, ClickEvent.class);
            case "pv":
                return objectMapper.treeToValue(node, PageViewEvent.class);
            case "intersection":
                return objectMapper.treeToValue(node, IntersectionEvent.class);
            case "error":
                return objectMapper.treeToValue(node, ErrorEvent.class);
            case "pv-duration":
                return objectMapper.treeToValue(node, PageViewTimeEvent.class);
        }

        throw new IllegalArgumentException("Unknown event type or event ID: " + eventType + " - " + eventId);
    }
}