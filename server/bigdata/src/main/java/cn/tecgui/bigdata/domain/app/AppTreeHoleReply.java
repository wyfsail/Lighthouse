package cn.tecgui.bigdata.domain.app;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 树洞回复表
 */
@TableName(value = "app_tree_hole_reply")
@Data
public class AppTreeHoleReply implements Serializable {
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 帖子ID
     */
    @TableField(value = "post_id")
    private Long postId;

    /**
     * 回复者名称
     */
    @TableField(value = "replier")
    private String replier;

    /**
     * 回复内容
     */
    @TableField(value = "content")
    private String content;

    /**
     * 是否AI回复 (1: 是, 0: 否)
     */
    @TableField(value = "is_ai")
    private Integer isAi;

    /**
     * 创建时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 逻辑删除
     */
    @TableField(value = "deleted")
    private Integer deleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
