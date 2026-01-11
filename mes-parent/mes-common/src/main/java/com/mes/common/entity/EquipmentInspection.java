package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_equipment_inspection")
public class EquipmentInspection {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String inspectionNo;
    
    private Long equipmentId;
    
    private String equipmentCode;
    
    private String equipmentName;
    
    private LocalDate inspectionDate;
    
    private String inspectionType;
    
    private String inspectionPerson;
    
    private String inspectionItems;
    
    private String inspectionResult;
    
    private String abnormalItems;
    
    private String handlingMeasures;
    
    private LocalDate nextInspectionDate;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
    
    private String createBy;
    
    private String updateBy;
}
