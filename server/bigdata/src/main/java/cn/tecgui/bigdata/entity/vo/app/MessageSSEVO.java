package cn.tecgui.bigdata.entity.vo.app;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageSSEVO {
    private String message;
    private String title;
    private String sender;
    private String receiver;
    private String date;
    private boolean isSys;
    private boolean isRead;
    private String type;

    public MessageSSEVO(MessageSSEVO msg) {
        this.message = msg.getMessage();
        this.title = msg.getTitle();
        this.sender = msg.getReceiver();
        this.receiver = msg.getSender();
        this.date = msg.getDate();
        this.isSys = msg.isSys();
        this.isRead = msg.isRead();
        this.type = msg.getType();
    }
}
