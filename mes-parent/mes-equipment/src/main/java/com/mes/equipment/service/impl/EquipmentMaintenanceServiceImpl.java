package com.mes.equipment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.EquipmentMaintenance;
import com.mes.equipment.mapper.EquipmentMaintenanceMapper;
import com.mes.equipment.service.EquipmentMaintenanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipmentMaintenanceServiceImpl extends ServiceImpl<EquipmentMaintenanceMapper, EquipmentMaintenance> implements EquipmentMaintenanceService {
    
    @Override
    public IPage<EquipmentMaintenance> getMaintenanceList(String maintenanceNo, Long equipmentId, String equipmentCode, String equipmentName, String maintenanceType, String maintenanceResult, Integer pageNum, Integer pageSize) {
        Page<EquipmentMaintenance> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<EquipmentMaintenance> wrapper = new LambdaQueryWrapper<>();
        
        if (maintenanceNo != null && !maintenanceNo.isEmpty()) {
            wrapper.like(EquipmentMaintenance::getMaintenanceNo, maintenanceNo);
        }
        
        if (equipmentId != null) {
            wrapper.eq(EquipmentMaintenance::getEquipmentId, equipmentId);
        }
        
        if (equipmentCode != null && !equipmentCode.isEmpty()) {
            wrapper.like(EquipmentMaintenance::getEquipmentCode, equipmentCode);
        }
        
        if (equipmentName != null && !equipmentName.isEmpty()) {
            wrapper.like(EquipmentMaintenance::getEquipmentName, equipmentName);
        }
        
        if (maintenanceType != null && !maintenanceType.isEmpty()) {
            wrapper.eq(EquipmentMaintenance::getMaintenanceType, maintenanceType);
        }
        
        if (maintenanceResult != null && !maintenanceResult.isEmpty()) {
            wrapper.eq(EquipmentMaintenance::getMaintenanceResult, maintenanceResult);
        }
        
        wrapper.orderByDesc(EquipmentMaintenance::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public EquipmentMaintenance getMaintenanceById(Long id) {
        return getById(id);
    }
    
    @Override
    public EquipmentMaintenance getMaintenanceByNo(String maintenanceNo) {
        LambdaQueryWrapper<EquipmentMaintenance> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EquipmentMaintenance::getMaintenanceNo, maintenanceNo);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createMaintenance(EquipmentMaintenance maintenance) {
        if (maintenance.getMaintenanceResult() == null) {
            maintenance.setMaintenanceResult("完成");
        }
        
        if (getMaintenanceByNo(maintenance.getMaintenanceNo()) != null) {
            throw new RuntimeException("维护单号已存在");
        }
        
        return save(maintenance);
    }
    
    @Override
    @Transactional
    public boolean updateMaintenance(EquipmentMaintenance maintenance) {
        EquipmentMaintenance existingMaintenance = getById(maintenance.getId());
        if (existingMaintenance == null) {
            throw new RuntimeException("维护记录不存在");
        }
        
        return updateById(maintenance);
    }
    
    @Override
    @Transactional
    public boolean deleteMaintenance(Long id) {
        EquipmentMaintenance maintenance = getById(id);
        if (maintenance == null) {
            throw new RuntimeException("维护记录不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean completeMaintenance(Long id) {
        EquipmentMaintenance maintenance = getById(id);
        if (maintenance == null) {
            throw new RuntimeException("维护记录不存在");
        }
        maintenance.setMaintenanceResult("完成");
        return updateById(maintenance);
    }
    
    @Override
    public long count() {
        return baseMapper.selectCount(null);
    }
}