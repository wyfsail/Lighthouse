package cn.tecgui.bigdata.entity.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserBullyingBO {
    private String uid;
    private Boolean bullyingPredicted;
}
