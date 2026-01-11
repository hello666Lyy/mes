package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("mes_equipment_fault")
public class EquipmentFault {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String faultNo;
    
    private Long equipmentId;
    
    private String equipmentCode;
    
    private String equipmentName;
    
    private LocalDateTime faultTime;
    
    private String faultDescription;
    
    private String faultLevel;
    
    private String faultType;
    
    private String reportPerson;
    
    private LocalDateTime reportTime;
    
    private String repairPerson;
    
    private LocalDateTime repairStartTime;
    
    private LocalDateTime repairEndTime;
    
    private String repairContent;
    
    private String repairResult;
    
    private Integer downtime;
    
    private BigDecimal repairCost;
    
    private String partsUsed;
    
    private String faultCause;
    
    private String preventiveMeasures;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
    
    private String createBy;
    
    private String updateBy;
}
