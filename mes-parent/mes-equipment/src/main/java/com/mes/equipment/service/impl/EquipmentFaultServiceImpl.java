package com.mes.equipment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.EquipmentFault;
import com.mes.equipment.mapper.EquipmentFaultMapper;
import com.mes.equipment.service.EquipmentFaultService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class EquipmentFaultServiceImpl extends ServiceImpl<EquipmentFaultMapper, EquipmentFault> implements EquipmentFaultService {
    
    @Override
    public IPage<EquipmentFault> getFaultList(String faultNo, Long equipmentId, String equipmentCode, String equipmentName, String faultLevel, String repairResult, Integer pageNum, Integer pageSize) {
        Page<EquipmentFault> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<EquipmentFault> wrapper = new LambdaQueryWrapper<>();
        
        if (faultNo != null && !faultNo.isEmpty()) {
            wrapper.like(EquipmentFault::getFaultNo, faultNo);
        }
        
        if (equipmentId != null) {
            wrapper.eq(EquipmentFault::getEquipmentId, equipmentId);
        }
        
        if (equipmentCode != null && !equipmentCode.isEmpty()) {
            wrapper.like(EquipmentFault::getEquipmentCode, equipmentCode);
        }
        
        if (equipmentName != null && !equipmentName.isEmpty()) {
            wrapper.like(EquipmentFault::getEquipmentName, equipmentName);
        }
        
        if (faultLevel != null && !faultLevel.isEmpty()) {
            wrapper.eq(EquipmentFault::getFaultLevel, faultLevel);
        }
        
        if (repairResult != null && !repairResult.isEmpty()) {
            wrapper.eq(EquipmentFault::getRepairResult, repairResult);
        }
        
        wrapper.orderByDesc(EquipmentFault::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public EquipmentFault getFaultById(Long id) {
        return getById(id);
    }
    
    @Override
    public EquipmentFault getFaultByNo(String faultNo) {
        LambdaQueryWrapper<EquipmentFault> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EquipmentFault::getFaultNo, faultNo);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createFault(EquipmentFault fault) {
        if (fault.getRepairResult() == null) {
            fault.setRepairResult("待维修");
        }
        
        if (fault.getFaultLevel() == null) {
            fault.setFaultLevel("一般");
        }
        
        if (getFaultByNo(fault.getFaultNo()) != null) {
            throw new RuntimeException("故障单号已存在");
        }
        
        return save(fault);
    }
    
    @Override
    @Transactional
    public boolean updateFault(EquipmentFault fault) {
        EquipmentFault existingFault = getById(fault.getId());
        if (existingFault == null) {
            throw new RuntimeException("故障记录不存在");
        }
        
        return updateById(fault);
    }
    
    @Override
    @Transactional
    public boolean deleteFault(Long id) {
        EquipmentFault fault = getById(id);
        if (fault == null) {
            throw new RuntimeException("故障记录不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean startRepair(Long id) {
        EquipmentFault fault = getById(id);
        if (fault == null) {
            throw new RuntimeException("故障记录不存在");
        }
        fault.setRepairResult("维修中");
        fault.setRepairStartTime(LocalDateTime.now());
        return updateById(fault);
    }
    
    @Override
    @Transactional
    public boolean completeRepair(Long id) {
        EquipmentFault fault = getById(id);
        if (fault == null) {
            throw new RuntimeException("故障记录不存在");
        }
        fault.setRepairResult("已完成");
        fault.setRepairEndTime(LocalDateTime.now());
        return updateById(fault);
    }
    
    @Override
    public long count() {
        return baseMapper.selectCount(null);
    }
}