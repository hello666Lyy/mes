package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("mes_production_record")
public class ProductionRecord {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String recordNo;
    
    private Long orderId;
    
    private String orderNo;
    
    private String productName;
    
    private String productCode;
    
    private Long processId;
    
    private String processName;
    
    private String processCode;
    
    private Integer producedQuantity;
    
    private Integer qualifiedQuantity;
    
    private Integer defectiveQuantity;
    
    private BigDecimal qualifiedRate;
    
    private String equipmentId;
    
    private String equipmentName;
    
    private String operatorId;
    
    private String operatorName;
    
    private LocalDateTime startTime;
    
    private LocalDateTime endTime;
    
    private Integer actualTime;
    
    private String status;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
