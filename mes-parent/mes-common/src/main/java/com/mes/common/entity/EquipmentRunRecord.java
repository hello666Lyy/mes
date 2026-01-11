package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_equipment_run_record")
public class EquipmentRunRecord {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private Long equipmentId;
    
    private String equipmentCode;
    
    private String equipmentName;
    
    private LocalDate runDate;
    
    private java.time.LocalTime startTime;
    
    private java.time.LocalTime endTime;
    
    private Integer runDuration;
    
    private String runStatus;
    
    private Integer productionQuantity;
    
    private BigDecimal energyConsumption;
    
    private String operator;
    
    private String abnormalDescription;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
}
