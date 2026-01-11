package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_quality_record")
public class QualityRecord {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String recordNo;
    
    private String inspectionNo;
    
    private String inspectionName;
    
    private String relatedOrderNo;
    
    private String relatedBatchNo;
    
    private String materialCode;
    
    private String materialName;
    
    private String inspectionItem;
    
    private String inspectionStandard;
    
    private String actualValue;
    
    private String unit;
    
    private String inspectionResult;
    
    private String qualifiedStatus;
    
    private String unqualifiedReason;
    
    private String handlingMeasures;
    
    private String responsiblePerson;
    
    private LocalDate recordDate;
    
    private String remark;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
    
    private String createBy;
    
    private String updateBy;
}
