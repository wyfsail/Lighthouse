package cn.tecgui.bigdata.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BodyDataVO {
    private String status;
    private Integer records;
    private Integer attacked;
    private Double rate;
}
