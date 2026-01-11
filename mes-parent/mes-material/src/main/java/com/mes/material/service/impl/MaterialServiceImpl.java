package com.mes.material.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.Material;
import com.mes.material.mapper.MaterialMapper;
import com.mes.material.service.MaterialService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class MaterialServiceImpl extends ServiceImpl<MaterialMapper, Material> implements MaterialService {
    
    @Override
    public IPage<Material> getMaterialList(String materialCode, String materialName, String materialType, Integer status, Integer pageNum, Integer pageSize) {
        Page<Material> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Material> wrapper = new LambdaQueryWrapper<>();
        
        if (materialCode != null && !materialCode.isEmpty()) {
            wrapper.like(Material::getMaterialCode, materialCode);
        }
        
        if (materialName != null && !materialName.isEmpty()) {
            wrapper.like(Material::getMaterialName, materialName);
        }
        
        if (materialType != null && !materialType.isEmpty()) {
            wrapper.eq(Material::getMaterialType, materialType);
        }
        
        if (status != null) {
            wrapper.eq(Material::getStatus, status);
        }
        
        wrapper.orderByDesc(Material::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public Material getMaterialById(Long id) {
        return getById(id);
    }
    
    @Override
    public Material getMaterialByCode(String materialCode) {
        LambdaQueryWrapper<Material> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Material::getMaterialCode, materialCode);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createMaterial(Material material) {
        if (material.getMaterialCode() == null || material.getMaterialCode().isEmpty()) {
            throw new RuntimeException("物料编码不能为空");
        }
        
        Material existingMaterial = getMaterialByCode(material.getMaterialCode());
        if (existingMaterial != null) {
            throw new RuntimeException("物料编码已存在");
        }
        
        if (material.getStatus() == null) {
            material.setStatus(1);
        }
        
        if (material.getStockQuantity() == null) {
            material.setStockQuantity(BigDecimal.ZERO);
        }
        
        if (material.getSafetyStock() == null) {
            material.setSafetyStock(BigDecimal.ZERO);
        }
        
        return save(material);
    }
    
    @Override
    @Transactional
    public boolean updateMaterial(Material material) {
        Material existingMaterial = getById(material.getId());
        if (existingMaterial == null) {
            throw new RuntimeException("物料不存在");
        }
        
        if (material.getMaterialName() != null) {
            existingMaterial.setMaterialName(material.getMaterialName());
        }
        if (material.getMaterialType() != null) {
            existingMaterial.setMaterialType(material.getMaterialType());
        }
        if (material.getSpecification() != null) {
            existingMaterial.setSpecification(material.getSpecification());
        }
        if (material.getUnit() != null) {
            existingMaterial.setUnit(material.getUnit());
        }
        if (material.getUnitPrice() != null) {
            existingMaterial.setUnitPrice(material.getUnitPrice());
        }
        if (material.getStockQuantity() != null) {
            existingMaterial.setStockQuantity(material.getStockQuantity());
        }
        if (material.getSafetyStock() != null) {
            existingMaterial.setSafetyStock(material.getSafetyStock());
        }
        if (material.getStatus() != null) {
            existingMaterial.setStatus(material.getStatus());
        }
        if (material.getRemark() != null) {
            existingMaterial.setRemark(material.getRemark());
        }
        
        return updateById(existingMaterial);
    }
    
    @Override
    @Transactional
    public boolean deleteMaterial(Long id) {
        Material material = getById(id);
        if (material == null) {
            throw new RuntimeException("物料不存在");
        }
        
        return removeById(id);
    }
    
    @Override
    public long count() {
        return baseMapper.selectCount(null);
    }
    
    @Override
    public long countLowStock() {
        LambdaQueryWrapper<Material> wrapper = new LambdaQueryWrapper<>();
        wrapper.apply("stock_quantity < safety_stock");
        return baseMapper.selectCount(wrapper);
    }
}
