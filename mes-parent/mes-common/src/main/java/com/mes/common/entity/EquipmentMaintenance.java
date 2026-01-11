package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_equipment_maintenance")
public class EquipmentMaintenance {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String maintenanceNo;
    
    private Long equipmentId;
    
    private String equipmentCode;
    
    private String equipmentName;
    
    private String maintenanceType;
    
    private LocalDate maintenanceDate;
    
    private String maintenanceContent;
    
    private String maintenancePerson;
    
    private String maintenanceResult;
    
    private BigDecimal cost;
    
    private String partsUsed;
    
    private LocalDate nextMaintenanceDate;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
    
    private String createBy;
    
    private String updateBy;
}
