package com.mes.equipment.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentInspection;

public interface EquipmentInspectionService {
    
    IPage<EquipmentInspection> getInspectionList(Long equipmentId, String equipmentCode, String equipmentName, String inspectionType, String inspectionResult, Integer pageNum, Integer pageSize);
    
    EquipmentInspection getInspectionById(Long id);
    
    boolean createInspection(EquipmentInspection inspection);
    
    boolean updateInspection(EquipmentInspection inspection);
    
    boolean deleteInspection(Long id);
    
    long count();
    
    long countByResult(String result);
}
