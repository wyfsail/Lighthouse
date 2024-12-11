package cn.tecgui.bigdata.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CozeChatBotResponse {
    private String access_token;
    private Integer expires_in;
}
