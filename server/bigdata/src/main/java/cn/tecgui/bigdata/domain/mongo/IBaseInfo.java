package cn.tecgui.bigdata.domain.mongo;

import cn.tecgui.bigdata.entity.vo.strcing.BaseInfo;
import com.anwen.mongo.annotation.ID;
import com.anwen.mongo.annotation.collection.CollectionName;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@NoArgsConstructor
@AllArgsConstructor
@CollectionName("base_info")
public class IBaseInfo extends BaseInfo {
    @ID
    private long id;

    public IBaseInfo(long id,BaseInfo baseInfo) {
        super(baseInfo);
        this.id = id;
    }
}
