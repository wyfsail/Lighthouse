package cn.tecgui.bigdata.entity.vo.ai;

import cn.tecgui.bigdata.entity.EmotionEnum;
import cn.tecgui.bigdata.entity.bo.EmotionBO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmotionVO {
    private String desc;
    private String result;
    private String type;

    /**
     * 获取指定类型对应的值。
     *
     * @param type 需要查询的类型。
     * @return 如果找到匹配的类型，返回对应的值；否则返回null。
     */
    public String getValue(Integer type) {
        for (EmotionEnum em : EmotionEnum.values()) {
            if (Objects.equals(em.getType(), type)) {
                return em.getValue();
            }
        }
        return null;
    }

    public EmotionVO(EmotionBO result) {
        this.desc = result.getDesc();
        this.result = result.getResult();
        this.type = getValue(result.getType());
    }
}