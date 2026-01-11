package com.mes.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PostUpdateRequest {
    
    @NotNull(message = "岗位ID不能为空")
    private Long id;
    
    @Size(max = 50, message = "岗位名称长度不能超过50")
    private String postName;
    
    @Size(max = 50, message = "岗位编码长度不能超过50")
    private String postCode;
    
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
    
    public String getPostName() {
        return postName;
    }
    
    public void setPostName(String postName) {
        this.postName = postName;
    }
    
    public String getPostCode() {
        return postCode;
    }
    
    public void setPostCode(String postCode) {
        this.postCode = postCode;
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
