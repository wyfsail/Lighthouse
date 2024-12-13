package cn.tecgui.bigdata.entity.bo;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserTagBO {
    @JsonProperty("personal")
    private String personal;

    private List<String> nature;

    @JsonProperty("keywords")
    private List<String> keywords = new ArrayList<>(); // 显式初始化

    @JsonCreator
    public UserTagBO(
            @JsonProperty("personal") String personal,
            @JsonProperty("keywords") List<String> keywords) {
        this.personal = personal;
        if (keywords != null) {
            this.keywords.addAll(keywords);
        }
    }
}