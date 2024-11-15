package cn.tecgui.bigdata.domain.app;

import cn.dev33.satoken.stp.StpUtil;
import cn.tecgui.bigdata.entity.vo.app.AppUserPageMethodVO;
import cn.tecgui.bigdata.utils.DateUtils;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 用户行为
 * @TableName app_user_page_method
 */
@TableName(value ="app_user_page_method")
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
     * @param vo
     */
    public AppUserPageMethod(AppUserPageMethodVO vo) {
        this.startTime= DateUtils.toLocalDateTime(Long.parseLong(vo.getStartTime()));
        this.endTime=DateUtils.toLocalDateTime(Long.parseLong(vo.getEndTime()));
        this.totalTime=Long.parseLong(vo.getEndTime())-Long.parseLong(vo.getStartTime());
        this.page=vo.getId();
        this.userUid= StpUtil.getLoginIdAsLong();
        this.isCommon=vo.isCommon()?1:0;
        this.isThumbsUp=vo.isThumbsUp()?1:0;
    }
    
    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        AppUserPageMethod other = (AppUserPageMethod) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
            && (this.getPage() == null ? other.getPage() == null : this.getPage().equals(other.getPage()))
            && (this.getUserUid() == null ? other.getUserUid() == null : this.getUserUid().equals(other.getUserUid()))
            && (this.getStartTime() == null ? other.getStartTime() == null : this.getStartTime().equals(other.getStartTime()))
            && (this.getEndTime() == null ? other.getEndTime() == null : this.getEndTime().equals(other.getEndTime()))
            && (this.getTotalTime() == null ? other.getTotalTime() == null : this.getTotalTime().equals(other.getTotalTime()))
            && (this.getIsCommon() == null ? other.getIsCommon() == null : this.getIsCommon().equals(other.getIsCommon()))
            && (this.getIsThumbsUp() == null ? other.getIsThumbsUp() == null : this.getIsThumbsUp().equals(other.getIsThumbsUp()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getPage() == null) ? 0 : getPage().hashCode());
        result = prime * result + ((getUserUid() == null) ? 0 : getUserUid().hashCode());
        result = prime * result + ((getStartTime() == null) ? 0 : getStartTime().hashCode());
        result = prime * result + ((getEndTime() == null) ? 0 : getEndTime().hashCode());
        result = prime * result + ((getTotalTime() == null) ? 0 : getTotalTime().hashCode());
        result = prime * result + ((getIsCommon() == null) ? 0 : getIsCommon().hashCode());
        result = prime * result + ((getIsThumbsUp() == null) ? 0 : getIsThumbsUp().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", page=").append(page);
        sb.append(", userUid=").append(userUid);
        sb.append(", startTime=").append(startTime);
        sb.append(", endTime=").append(endTime);
        sb.append(", totalTime=").append(totalTime);
        sb.append(", isCommon=").append(isCommon);
        sb.append(", isThumbsUp=").append(isThumbsUp);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}