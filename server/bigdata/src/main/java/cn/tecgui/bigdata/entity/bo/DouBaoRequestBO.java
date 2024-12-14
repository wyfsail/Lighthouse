package cn.tecgui.bigdata.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DouBaoRequestBO {
    private String model;
    private boolean stream;
    private List<DouBaoMessageBO> messages=new ArrayList<>();

    public void putMessage(DouBaoMessageBO douBaoMessageBO){
        this.messages.add(douBaoMessageBO);
    }
}
