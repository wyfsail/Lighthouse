package cn.tecgui.bigdata.entity.vo.sys;

import cn.tecgui.bigdata.domain.sys.SysMenu;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SysMenuVO implements Serializable {
    private Long id;
    private String name;
    private String type;
    private String url;
    private String permission;
    private String icon;
    private Long parent;
    private ArrayList<SysMenuVO> children;

    public SysMenuVO(SysMenu sysMenu) {
        this.id = sysMenu.getId();
        this.name = sysMenu.getName();
        this.type = sysMenu.getType();
        this.url = sysMenu.getUrl();
        this.permission = sysMenu.getPermission();
        this.icon = sysMenu.getIcon();
        this.parent = sysMenu.getParent();
        this.children = new ArrayList<SysMenuVO>();
    }

    public void putChildren(SysMenuVO children) {
        System.out.println("putChildren");
        this.children.add(children);
    }
}
