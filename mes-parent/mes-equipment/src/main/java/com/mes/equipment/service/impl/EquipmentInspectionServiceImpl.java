package com.mes.equipment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mes.common.entity.EquipmentInspection;
import com.mes.equipment.mapper.EquipmentInspectionMapper;
import com.mes.equipment.service.EquipmentInspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EquipmentInspectionServiceImpl implements EquipmentInspectionService {
    
    @Autowired
    private EquipmentInspectionMapper equipmentInspectionMapper;
    
    @Override
    public IPage<EquipmentInspection> getInspectionList(Long equipmentId, String equipmentCode, String equipmentName, String inspectionType, String inspectionResult, Integer pageNum, Integer pageSize) {
        Page<EquipmentInspection> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<EquipmentInspection> wrapper = new LambdaQueryWrapper<>();
        
        if (equipmentId != null) {
            wrapper.eq(EquipmentInspection::getEquipmentId, equipmentId);
        }
        if (equipmentCode != null && !equipmentCode.isEmpty()) {
            wrapper.like(EquipmentInspection::getEquipmentCode, equipmentCode);
        }
        if (equipmentName != null && !equipmentName.isEmpty()) {
            wrapper.like(EquipmentInspection::getEquipmentName, equipmentName);
        }
        if (inspectionType != null && !inspectionType.isEmpty()) {
            wrapper.eq(EquipmentInspection::getInspectionType, inspectionType);
        }
        if (inspectionResult != null && !inspectionResult.isEmpty()) {
            wrapper.eq(EquipmentInspection::getInspectionResult, inspectionResult);
        }
        
        wrapper.orderByDesc(EquipmentInspection::getInspectionDate);
        
        return equipmentInspectionMapper.selectPage(page, wrapper);
    }
    
    @Override
    public EquipmentInspection getInspectionById(Long id) {
        return equipmentInspectionMapper.selectById(id);
    }
    
    @Override
    public boolean createInspection(EquipmentInspection inspection) {
        return equipmentInspectionMapper.insert(inspection) > 0;
    }
    
    @Override
    public boolean updateInspection(EquipmentInspection inspection) {
        return equipmentInspectionMapper.updateById(inspection) > 0;
    }
    
    @Override
    public boolean deleteInspection(Long id) {
        return equipmentInspectionMapper.deleteById(id) > 0;
    }
    
    @Override
    public long count() {
        return equipmentInspectionMapper.selectCount(null);
    }
    
    @Override
    public long countByResult(String result) {
        return equipmentInspectionMapper.countByResult(result);
    }
}
