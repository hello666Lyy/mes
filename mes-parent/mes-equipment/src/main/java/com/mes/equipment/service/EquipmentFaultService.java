package com.mes.equipment.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentFault;

public interface EquipmentFaultService {
    
    IPage<EquipmentFault> getFaultList(String faultNo, Long equipmentId, String equipmentCode, String equipmentName, String faultLevel, String repairResult, Integer pageNum, Integer pageSize);
    
    EquipmentFault getFaultById(Long id);
    
    EquipmentFault getFaultByNo(String faultNo);
    
    boolean createFault(EquipmentFault fault);
    
    boolean updateFault(EquipmentFault fault);
    
    boolean deleteFault(Long id);
    
    boolean startRepair(Long id);
    
    boolean completeRepair(Long id);
    
    long count();
}