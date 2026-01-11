package com.mes.equipment.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.Equipment;

public interface EquipmentService {
    
    IPage<Equipment> getEquipmentList(String equipmentCode, String equipmentName, String equipmentType, String status, Integer pageNum, Integer pageSize);
    
    Equipment getEquipmentById(Long id);
    
    Equipment getEquipmentByCode(String equipmentCode);
    
    boolean createEquipment(Equipment equipment);
    
    boolean updateEquipment(Equipment equipment);
    
    boolean deleteEquipment(Long id);
    
    boolean updateEquipmentStatus(Long id, String status);
    
    long count();
    
    long countByStatus(String status);
}