package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("mes_production_process")
public class ProductionProcess {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String processCode;
    
    private String processName;
    
    private String processType;
    
    private String productType;
    
    private Integer sequence;
    
    private String equipmentId;
    
    private String equipmentName;
    
    private Integer standardTime;
    
    private BigDecimal standardCost;
    
    private String qualityStandard;
    
    private String operationGuide;
    
    private String status;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
