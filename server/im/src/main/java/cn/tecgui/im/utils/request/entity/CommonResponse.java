package cn.tecgui.im.utils.request.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CommonResponse implements Serializable {
     private String ActionStatus;
     private String ErrorInfo;
     private String ErrorCode;

}
