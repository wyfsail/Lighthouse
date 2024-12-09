package cn.tecgui.bigdata.domain.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.bigdata.entity.vo.app.AppUserPageMethodVO;
import cn.tecgui.bigdata.utils.DateUtils;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 用户行为
 *
 * @TableName app_user_page_method
 */
@TableName(value = "app_user_page_method")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppUserPageMethod implements Serializable {
    /**
     * 唯一id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 帖子id
     */
    @TableField(value = "page")
    private Long page;

    /**
     * 用户id
     */
    @TableField(value = "user_uid")
    private Long userUid;

    /**
     * 进入时间
     */
    @TableField(value = "start_time")
    private LocalDateTime startTime;

    /**
     * 离开时间
     */
    @TableField(value = "end_time")
    private LocalDateTime endTime;

    /**
     * 离开时间
     */
    @TableField(value = "create_time")
    private LocalDateTime createTime;

    /**
     * 总时长
     */
    @TableField(value = "total_time")
    private Long totalTime;

    /**
     * 是否评论
     */
    @TableField(value = "is_common")
    private Integer isCommon;

    /**
     * 是否点赞
     */
    @TableField(value = "is_thumbs_up")
    private Integer isThumbsUp;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    /**
     * 构造器
     *
     * @param vo
     */
    public AppUserPageMethod(AppUserPageMethodVO vo) {
        this.startTime = DateUtils.toLocalDateTime(Long.parseLong(vo.getStartTime()));
        this.endTime = DateUtils.toLocalDateTime(Long.parseLong(vo.getEndTime()));
        this.totalTime = Long.parseLong(vo.getEndTime()) - Long.parseLong(vo.getStartTime());
        this.page = vo.getId();
        this.userUid = StpUtil.getLoginIdAsLong();
        this.isCommon = vo.isCommon() ? 1 : 0;
        this.isThumbsUp = vo.isThumbsUp() ? 1 : 0;
        this.createTime = LocalDateTime.now();
    }
}