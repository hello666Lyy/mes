package com.mes.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DeptUpdateRequest {
    
    @NotNull(message = "部门ID不能为空")
    private Long id;
    
    private Long parentId;
    
    @Size(max = 50, message = "部门名称长度不能超过50")
    private String deptName;
    
    @Size(max = 50, message = "部门编码长度不能超过50")
    private String deptCode;
    
    @Size(max = 50, message = "负责人长度不能超过50")
    private String leader;
    
    @Size(max = 20, message = "联系电话长度不能超过20")
    private String phone;
    
    @Size(max = 100, message = "邮箱长度不能超过100")
    private String email;
    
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
    
    public String getDeptName() {
        return deptName;
    }
    
    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
    
    public String getDeptCode() {
        return deptCode;
    }
    
    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }
    
    public String getLeader() {
        return leader;
    }
    
    public void setLeader(String leader) {
        this.leader = leader;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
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
