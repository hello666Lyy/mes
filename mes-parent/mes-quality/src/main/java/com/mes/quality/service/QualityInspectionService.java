package com.mes.quality.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.mes.common.entity.QualityInspection;

import java.time.LocalDate;
import java.util.List;

public interface QualityInspectionService extends IService<QualityInspection> {
    
    List<QualityInspection> findByInspectionDate(LocalDate date);
    
    List<QualityInspection> findByInspectionResult(String result);
    
    List<QualityInspection> findByRelatedOrderNo(String orderNo);
    
    List<QualityInspection> findByMaterialCode(String materialCode);
    
    long countByResult(String result);
    
    long countByStatus(String status);
    
    String generateInspectionNo();
}
