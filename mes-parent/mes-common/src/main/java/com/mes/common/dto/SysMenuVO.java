package com.mes.common.dto;

import java.io.Serializable;
import java.util.List;

public class SysMenuVO implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Long id;
    
    private Long parentId;
    
    private String menuName;
    
    private String menuType;
    
    private String menuCode;
    
    private String path;
    
    private String component;
    
    private String icon;
    
    private Integer sort;
    
    private List<SysMenuVO> children;
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getParentId() {
        return parentId;
    }
    
    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }
    
    public String getMenuName() {
        return menuName;
    }
    
    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }
    
    public String getMenuType() {
        return menuType;
    }
    
    public void setMenuType(String menuType) {
        this.menuType = menuType;
    }
    
    public String getMenuCode() {
        return menuCode;
    }
    
    public void setMenuCode(String menuCode) {
        this.menuCode = menuCode;
    }
    
    public String getPath() {
        return path;
    }
    
    public void setPath(String path) {
        this.path = path;
    }
    
    public String getComponent() {
        return component;
    }
    
    public void setComponent(String component) {
        this.component = component;
    }
    
    public String getIcon() {
        return icon;
    }
    
    public void setIcon(String icon) {
        this.icon = icon;
    }
    
    public Integer getSort() {
        return sort;
    }
    
    public void setSort(Integer sort) {
        this.sort = sort;
    }
    
    public List<SysMenuVO> getChildren() {
        return children;
    }
    
    public void setChildren(List<SysMenuVO> children) {
        this.children = children;
    }
}
