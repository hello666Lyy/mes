package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_material_outbound")
public class MaterialOutbound {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String outboundNo;
    
    private Long materialId;
    
    private String materialCode;
    
    private String materialName;
    
    private String materialType;
    
    private String specification;
    
    private String unit;
    
    private BigDecimal outboundQuantity;
    
    private BigDecimal unitPrice;
    
    private BigDecimal totalPrice;
    
    private String receiver;
    
    private LocalDate outboundDate;
    
    private String outboundType;
    
    private String operator;
    
    private Integer status;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
