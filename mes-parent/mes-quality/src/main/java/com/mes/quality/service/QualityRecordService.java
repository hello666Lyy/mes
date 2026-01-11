package com.mes.quality.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mes.common.entity.QualityRecord;

import java.time.LocalDate;
import java.util.List;

public interface QualityRecordService extends IService<QualityRecord> {
    
    List<QualityRecord> findByRecordDate(LocalDate date);
    
    List<QualityRecord> findByInspectionNo(String inspectionNo);
    
    List<QualityRecord> findByRelatedOrderNo(String orderNo);
    
    List<QualityRecord> findByMaterialCode(String materialCode);
    
    List<QualityRecord> findByQualifiedStatus(String status);
    
    long countByQualifiedStatus(String status);
    
    long countByInspectionResult(String result);
    
    String generateRecordNo();
}
