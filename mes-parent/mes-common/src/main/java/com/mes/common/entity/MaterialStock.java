package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("mes_material_stock")
public class MaterialStock {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long materialId;
    
    private String materialCode;
    
    private String materialName;
    
    private String materialType;
    
    private String specification;
    
    private String unit;
    
    private BigDecimal currentQuantity;
    
    private BigDecimal safetyStock;
    
    private String warehouseLocation;
    
    private Integer status;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
