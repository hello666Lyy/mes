package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_equipment")
public class Equipment {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String equipmentCode;
    
    private String equipmentName;
    
    private String equipmentType;
    
    private String model;
    
    private String manufacturer;
    
    private LocalDate manufactureDate;
    
    private LocalDate purchaseDate;
    
    private LocalDate installationDate;
    
    private String serialNumber;
    
    private String location;
    
    private Long departmentId;
    
    private String departmentName;
    
    private String responsiblePerson;
    
    private String status;
    
    private Integer maintenanceCycle;
    
    private LocalDate lastMaintenanceDate;
    
    private LocalDate nextMaintenanceDate;
    
    private BigDecimal ratedPower;
    
    private String ratedVoltage;
    
    private String ratedCurrent;
    
    private BigDecimal equipmentValue;
    
    private Integer depreciationYears;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
    
    private String createBy;
    
    private String updateBy;
}
