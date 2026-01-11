package com.mes.equipment.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.Equipment;
import com.mes.equipment.mapper.EquipmentMapper;
import com.mes.equipment.service.EquipmentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EquipmentServiceImpl extends ServiceImpl<EquipmentMapper, Equipment> implements EquipmentService {
    
    @Override
    public IPage<Equipment> getEquipmentList(String equipmentCode, String equipmentName, String equipmentType, String status, Integer pageNum, Integer pageSize) {
        Page<Equipment> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        
        if (equipmentCode != null && !equipmentCode.isEmpty()) {
            wrapper.like(Equipment::getEquipmentCode, equipmentCode);
        }
        
        if (equipmentName != null && !equipmentName.isEmpty()) {
            wrapper.like(Equipment::getEquipmentName, equipmentName);
        }
        
        if (equipmentType != null && !equipmentType.isEmpty()) {
            wrapper.eq(Equipment::getEquipmentType, equipmentType);
        }
        
        if (status != null && !status.isEmpty()) {
            wrapper.eq(Equipment::getStatus, status);
        }
        
        wrapper.orderByDesc(Equipment::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public Equipment getEquipmentById(Long id) {
        return getById(id);
    }
    
    @Override
    public Equipment getEquipmentByCode(String equipmentCode) {
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Equipment::getEquipmentCode, equipmentCode);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createEquipment(Equipment equipment) {
        if (equipment.getStatus() == null) {
            equipment.setStatus("正常");
        }
        
        if (getEquipmentByCode(equipment.getEquipmentCode()) != null) {
            throw new RuntimeException("设备编码已存在");
        }
        
        return save(equipment);
    }
    
    @Override
    @Transactional
    public boolean updateEquipment(Equipment equipment) {
        Equipment existingEquipment = getById(equipment.getId());
        if (existingEquipment == null) {
            throw new RuntimeException("设备不存在");
        }
        
        if (!existingEquipment.getEquipmentCode().equals(equipment.getEquipmentCode())) {
            if (getEquipmentByCode(equipment.getEquipmentCode()) != null) {
                throw new RuntimeException("设备编码已存在");
            }
        }
        
        return updateById(equipment);
    }
    
    @Override
    @Transactional
    public boolean deleteEquipment(Long id) {
        Equipment equipment = getById(id);
        if (equipment == null) {
            throw new RuntimeException("设备不存在");
        }
        if ("维修中".equals(equipment.getStatus())) {
            throw new RuntimeException("维修中的设备不能删除");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateEquipmentStatus(Long id, String status) {
        Equipment equipment = getById(id);
        if (equipment == null) {
            throw new RuntimeException("设备不存在");
        }
        equipment.setStatus(status);
        return updateById(equipment);
    }
    
    @Override
    public long count() {
        return baseMapper.selectCount(null);
    }
    
    @Override
    public long countByStatus(String status) {
        LambdaQueryWrapper<Equipment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Equipment::getStatus, status);
        return baseMapper.selectCount(wrapper);
    }
}