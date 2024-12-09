package cn.tecgui.bigdata.domain.app;

import cn.tecgui.bigdata.entity.vo.app.AppCreatePageVo;
import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 贴子
 *
 * @TableName app_pages
 */
@TableName(value = "app_pages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppPages implements Serializable {
    /**
     *
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户标识
     */
    @TableField(value = "user_uid")
    private Long userUid;

    /**
     * 标题
     */
    @TableField(value = "title")
    private String title;

    /**
     * 内容
     */
    @TableField(value = "content")
    private String content;

    /**
     * 评论数
     */
    @TableField(value = "common_num")
    private Integer commonNum;

    /**
     * 点赞数
     */
    @TableField(value = "thumbs_up_num")
    private Integer thumbsUpNum;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 逻辑删除
     */
    @TableLogic
    @JsonIgnore
    @TableField(value = "deleted")
    private Integer deleted;

    /**
     * 话题
     */
    @TableField(value = "topic")
    private String topic;

    /**
     * 类型
     */
    @TableField(value = "type")
    private String type;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public AppPages(AppCreatePageVo vo, Long uid) {
        this.userUid = uid;
        this.title = vo.getTitle();
        this.content = vo.getContent();
        this.type = vo.getType();
        this.topic = vo.getTopic();
        this.thumbsUpNum = 0;
        this.createTime = LocalDateTime.now();
        this.commonNum = 0;
    }
}