package com.mes.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class MenuUpdateRequest {
    
    @NotNull(message = "菜单ID不能为空")
    private Long id;
    
    private Long parentId;
    
    @Size(max = 50, message = "菜单名称长度不能超过50")
    private String menuName;
    
    private String menuType;
    
    @Size(max = 200, message = "路由路径长度不能超过200")
    private String path;
    
    @Size(max = 200, message = "组件路径长度不能超过200")
    private String component;
    
    @Size(max = 50, message = "图标长度不能超过50")
    private String icon;
    
    @Size(max = 100, message = "权限标识长度不能超过100")
    private String permission;
    
    private Integer sort;
    
    private Integer status;
    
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
    
    public String getPermission() {
        return permission;
    }
    
    public void setPermission(String permission) {
        this.permission = permission;
    }
    
    public Integer getSort() {
        return sort;
    }
    
    public void setSort(Integer sort) {
        this.sort = sort;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
}
