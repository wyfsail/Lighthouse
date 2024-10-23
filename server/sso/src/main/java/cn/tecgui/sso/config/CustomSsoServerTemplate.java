package cn.tecgui.sso.config;

import cn.dev33.satoken.sso.template.SaSsoServerTemplate;
import cn.tecgui.sso.domain.SysClient;
import cn.tecgui.sso.service.SysClientService;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 重写 SaSsoServerTemplate 部分方法，增强功能
 */
@Component
public class CustomSsoServerTemplate extends SaSsoServerTemplate {
    private final SysClientService sysClientService;

    public CustomSsoServerTemplate(SysClientService sysClientService) {
        this.sysClientService = sysClientService;
    }

    @Override
    public String getAllowUrl() {
        List<SysClient> list = sysClientService.selectList();
        List<String> s=new ArrayList<String>();
        for (SysClient sysClient : list) {
            s.add(sysClient.getUrl());
        }
        return String.join(", ", s);
    }
}
