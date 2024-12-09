package cn.tecgui.bigdata.entity.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GenderBullyingVO {
    private String gender;
    private Integer bullied;
    private Integer total;
    private Double incidence;
}
