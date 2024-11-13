package cn.tecgui.bigdata.entity.vo.sys;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
public class TreeSelectVO {
    private String name;
    private String value;
    private List<TreeSelectVO> children;

    public TreeSelectVO() {
        this.children = new ArrayList<>();
    }
}
