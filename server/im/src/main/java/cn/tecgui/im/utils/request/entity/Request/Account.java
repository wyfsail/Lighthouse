package cn.tecgui.im.utils.request.entity.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

//添加账号操作构建
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Account implements Serializable {
    private String UserID;
    private String Nick;
    private String FaceUrl;
}
