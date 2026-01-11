package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_production_order")
public class ProductionOrder {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String orderNo;
    
    private String productName;
    
    private String productCode;
    
    private String productType;
    
    private String specification;
    
    private Integer planQuantity;
    
    private Integer completedQuantity;
    
    private BigDecimal unitPrice;
    
    private BigDecimal totalAmount;
    
    private LocalDate planStartDate;
    
    private LocalDate planEndDate;
    
    private LocalDate actualStartDate;
    
    private LocalDate actualEndDate;
    
    private String customerId;
    
    private String customerName;
    
    private String priority;
    
    private String status;
    
    private String operator;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
