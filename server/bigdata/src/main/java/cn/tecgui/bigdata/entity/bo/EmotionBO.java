package cn.tecgui.bigdata.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmotionBO {
    private String desc;
    private String result;
    private int type;
}
