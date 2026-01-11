package com.mes.equipment.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentRunRecord;

public interface EquipmentRunRecordService {
    
    IPage<EquipmentRunRecord> getRunRecordList(Long equipmentId, String runDate, String runStatus, Integer pageNum, Integer pageSize);
    
    EquipmentRunRecord getRunRecordById(Long id);
    
    boolean createRunRecord(EquipmentRunRecord runRecord);
    
    boolean updateRunRecord(EquipmentRunRecord runRecord);
    
    boolean deleteRunRecord(Long id);
}