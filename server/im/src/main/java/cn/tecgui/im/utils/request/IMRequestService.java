package cn.tecgui.im.utils.request;

import cn.tecgui.im.utils.request.entity.Request.Account;
import com.dtflys.forest.annotation.JSONBody;
import com.dtflys.forest.annotation.Post;
import com.dtflys.forest.annotation.Var;

public interface IMRequestService {
    @Post(url = "{url}")
    String addAccount(@Var("url") String url,@JSONBody String data);
}
