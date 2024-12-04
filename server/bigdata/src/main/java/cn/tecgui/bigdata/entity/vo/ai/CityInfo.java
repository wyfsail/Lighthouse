package cn.tecgui.bigdata.entity.vo.ai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CityInfo {
    private String city;
    private String condition;
    private String date;
    private String img;
    private String poetry;
    private String temp_high;
    private String temp_low;
}
