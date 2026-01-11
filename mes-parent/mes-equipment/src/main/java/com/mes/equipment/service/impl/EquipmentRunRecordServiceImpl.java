package com.mes.equipment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.EquipmentRunRecord;
import com.mes.equipment.mapper.EquipmentRunRecordMapper;
import com.mes.equipment.service.EquipmentRunRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipmentRunRecordServiceImpl extends ServiceImpl<EquipmentRunRecordMapper, EquipmentRunRecord> implements EquipmentRunRecordService {
    
    @Override
    public IPage<EquipmentRunRecord> getRunRecordList(Long equipmentId, String runDate, String runStatus, Integer pageNum, Integer pageSize) {
        Page<EquipmentRunRecord> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<EquipmentRunRecord> wrapper = new LambdaQueryWrapper<>();
        
        if (equipmentId != null) {
            wrapper.eq(EquipmentRunRecord::getEquipmentId, equipmentId);
        }
        
        if (runDate != null && !runDate.isEmpty()) {
            wrapper.like(EquipmentRunRecord::getRunDate, runDate);
        }
        
        if (runStatus != null && !runStatus.isEmpty()) {
            wrapper.eq(EquipmentRunRecord::getRunStatus, runStatus);
        }
        
        wrapper.orderByDesc(EquipmentRunRecord::getRunDate);
        
        return page(page, wrapper);
    }
    
    @Override
    public EquipmentRunRecord getRunRecordById(Long id) {
        return getById(id);
    }
    
    @Override
    @Transactional
    public boolean createRunRecord(EquipmentRunRecord runRecord) {
        if (runRecord.getRunStatus() == null) {
            runRecord.setRunStatus("正常");
        }
        
        return save(runRecord);
    }
    
    @Override
    @Transactional
    public boolean updateRunRecord(EquipmentRunRecord runRecord) {
        EquipmentRunRecord existingRunRecord = getById(runRecord.getId());
        if (existingRunRecord == null) {
            throw new RuntimeException("运行记录不存在");
        }
        
        return updateById(runRecord);
    }
    
    @Override
    @Transactional
    public boolean deleteRunRecord(Long id) {
        EquipmentRunRecord runRecord = getById(id);
        if (runRecord == null) {
            throw new RuntimeException("运行记录不存在");
        }
        return removeById(id);
    }
}