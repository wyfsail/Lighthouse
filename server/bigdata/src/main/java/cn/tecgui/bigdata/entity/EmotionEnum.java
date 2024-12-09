package cn.tecgui.bigdata.entity;

import lombok.Getter;

import java.util.Objects;

@Getter
public enum EmotionEnum {
    ExpressEmotions(0,"表达感情"),
    MakeSuggestions(1,"提出建议"),
    Complain(2,"吐槽"),
    Other(3,"其他");

    private final Integer type;
    private final String value;
    
    EmotionEnum(Integer type, String value) {
        this.type = type;
        this.value = value;
    }
}
