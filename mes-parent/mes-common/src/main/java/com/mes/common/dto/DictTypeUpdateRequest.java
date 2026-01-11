package com.mes.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class DictTypeUpdateRequest {
    
    @NotNull(message = "字典类型ID不能为空")
    private Long id;
    
    @Size(max = 100, message = "字典名称长度不能超过100")
    private String dictName;
    
    @Size(max = 100, message = "字典类型长度不能超过100")
    private String dictType;
    
    @Size(max = 500, message = "描述长度不能超过500")
    private String description;
    
    private Integer status;
    
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getDictName() {
        return dictName;
    }
    
    public void setDictName(String dictName) {
        this.dictName = dictName;
    }
    
    public String getDictType() {
        return dictType;
    }
    
    public void setDictType(String dictType) {
        this.dictType = dictType;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
}
