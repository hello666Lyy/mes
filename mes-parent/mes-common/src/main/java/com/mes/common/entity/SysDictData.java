package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_dict_data")
public class SysDictData {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long dictTypeId;
    
    private String dictLabel;
    
    private String dictValue;
    
    private String dictType;
    
    private Integer sort;
    
    private String cssClass;
    
    private String listClass;
    
    private Integer isDefault;
    
    private Integer status;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
