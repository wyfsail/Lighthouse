package cn.tecgui.bigdata.entity.vo.strcing;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WebEventInfo {
    private BaseInfo baseInfo;
    private List<Map<String, Object>> eventInfo;
}
