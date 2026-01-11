package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("mes_material")
public class Material {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String materialCode;
    
    private String materialName;
    
    private String materialType;
    
    private String specification;
    
    private String unit;
    
    private Integer status;
    
    private BigDecimal stockQuantity;
    
    private BigDecimal safetyStock;
    
    private BigDecimal unitPrice;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}