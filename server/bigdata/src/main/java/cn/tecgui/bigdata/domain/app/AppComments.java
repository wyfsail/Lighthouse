package cn.tecgui.bigdata.domain.app;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 评论管理
 * @TableName app_common
 */
@TableName(value ="app_comments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppComments implements Serializable {
    /**
     * 唯一id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 文章id
     */
    @TableField(value = "page_id")
    private Long pageId;

    /**
     * 用户id
     */
    @TableField(value = "user_uid")
    private Long userUid;

    /**
     * 父评论
     */
    @TableField(value = "parent")
    private Long parent;

    /**
     * 内容
     */
    @TableField(value = "content")
    private String content;

    /**
     * 回复对象
     */
    @TableField(value = "for_user")
    private Long forUser;

    /**
     * 点赞数
     */
    @TableField(value = "thumbs_up")
    private Integer thumbsUp;

    /**
     * 更新时间
     */
    @TableField(value = "update_time")
    private LocalDateTime updateTime;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 逻辑删除
     */
    @TableLogic
    @TableField(value = "deleted")
    private Integer deleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}