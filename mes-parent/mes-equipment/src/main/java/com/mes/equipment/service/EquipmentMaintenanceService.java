package com.mes.equipment.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentMaintenance;

public interface EquipmentMaintenanceService {
    
    IPage<EquipmentMaintenance> getMaintenanceList(String maintenanceNo, Long equipmentId, String equipmentCode, String equipmentName, String maintenanceType, String maintenanceResult, Integer pageNum, Integer pageSize);
    
    EquipmentMaintenance getMaintenanceById(Long id);
    
    EquipmentMaintenance getMaintenanceByNo(String maintenanceNo);
    
    boolean createMaintenance(EquipmentMaintenance maintenance);
    
    boolean updateMaintenance(EquipmentMaintenance maintenance);
    
    boolean deleteMaintenance(Long id);
    
    boolean completeMaintenance(Long id);
    
    long count();
}