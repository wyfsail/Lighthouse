package cn.tecgui.bigdata.domain.app;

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
 * 点赞表
 *
 * @TableName app_thumbs_up
 */
@TableName(value = "app_thumbs_up")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppThumbsUp implements Serializable {
    /**
     * 唯一id
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 用户id
     */
    @TableField(value = "user")
    private Long user;

    /**
     * 文章或评论
     */
    @TableField(value = "for_type")
    private String forType;

    /**
     * 对象uid
     */
    @TableField(value = "for_uid")
    private Long forUid;

    /**
     * 时间
     */
    @TableField(value = "date_time")
    private LocalDateTime dateTime;

    /**
     * 逻辑删除
     */
    @TableField(value = "deleted")
    private Integer deleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

    public AppThumbsUp(long loginIdAsLong, String page, String id) {
        this.user = loginIdAsLong;
        this.forType = page;
        this.forUid = Long.parseLong(id);
        this.dateTime = LocalDateTime.now();
        this.deleted = 0;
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
        AppThumbsUp other = (AppThumbsUp) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                && (this.getUser() == null ? other.getUser() == null : this.getUser().equals(other.getUser()))
                && (this.getForType() == null ? other.getForType() == null : this.getForType().equals(other.getForType()))
                && (this.getForUid() == null ? other.getForUid() == null : this.getForUid().equals(other.getForUid()))
                && (this.getDateTime() == null ? other.getDateTime() == null : this.getDateTime().equals(other.getDateTime()))
                && (this.getDeleted() == null ? other.getDeleted() == null : this.getDeleted().equals(other.getDeleted()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getUser() == null) ? 0 : getUser().hashCode());
        result = prime * result + ((getForType() == null) ? 0 : getForType().hashCode());
        result = prime * result + ((getForUid() == null) ? 0 : getForUid().hashCode());
        result = prime * result + ((getDateTime() == null) ? 0 : getDateTime().hashCode());
        result = prime * result + ((getDeleted() == null) ? 0 : getDeleted().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", user=").append(user);
        sb.append(", forType=").append(forType);
        sb.append(", forUid=").append(forUid);
        sb.append(", dateTime=").append(dateTime);
        sb.append(", delete=").append(deleted);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}