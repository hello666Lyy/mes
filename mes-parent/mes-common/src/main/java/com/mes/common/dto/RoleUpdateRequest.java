package com.mes.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class RoleUpdateRequest {
    
    @NotNull(message = "角色ID不能为空")
    private Long id;
    
    @Size(max = 50, message = "角色名称长度不能超过50")
    private String roleName;
    
    @Size(max = 50, message = "角色编码长度不能超过50")
    private String roleCode;
    
    @Size(max = 200, message = "描述长度不能超过200")
    private String description;
    
    private Integer sort;
    
    private Integer status;
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getRoleName() {
        return roleName;
    }
    
    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }
    
    public String getRoleCode() {
        return roleCode;
    }
    
    public void setRoleCode(String roleCode) {
        this.roleCode = roleCode;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
