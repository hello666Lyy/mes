package com.mes.common.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("mes_quality_inspection")
public class QualityInspection {
    
    @TableId(type = IdType.AUTO)
    private Long id;
    
    private String inspectionNo;
    
    private String inspectionName;
    
    private String inspectionType;
    
    private String relatedOrderNo;
    
    private String relatedBatchNo;
    
    private String materialCode;
    
    private String materialName;
    
    private String inspectionStandard;
    
    private String inspectionMethod;
    
    private String inspectionItems;
    
    private LocalDate inspectionDate;
    
    private String inspectionPerson;
    
    private String inspectionResult;
    
    private String qualifiedItems;
    
    private String unqualifiedItems;
    
    private Integer qualifiedCount;
    
    private Integer unqualifiedCount;
    
    private String handlingMeasures;
    
    private String remark;
    
    private String status;
    
    private LocalDateTime createTime;
    
    private LocalDateTime updateTime;
    
    private String createBy;
    
    private String updateBy;
}
