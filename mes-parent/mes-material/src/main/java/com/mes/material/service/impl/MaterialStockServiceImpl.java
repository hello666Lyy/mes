package com.mes.material.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.MaterialStock;
import com.mes.material.mapper.MaterialStockMapper;
import com.mes.material.service.MaterialStockService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class MaterialStockServiceImpl extends ServiceImpl<MaterialStockMapper, MaterialStock> implements MaterialStockService {
    
    @Override
    public IPage<MaterialStock> getStockList(String materialCode, String materialName, String materialType, Integer status, Integer pageNum, Integer pageSize) {
        Page<MaterialStock> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<MaterialStock> wrapper = new LambdaQueryWrapper<>();
        
        if (materialCode != null && !materialCode.isEmpty()) {
            wrapper.like(MaterialStock::getMaterialCode, materialCode);
        }
        
        if (materialName != null && !materialName.isEmpty()) {
            wrapper.like(MaterialStock::getMaterialName, materialName);
        }
        
        if (materialType != null && !materialType.isEmpty()) {
            wrapper.eq(MaterialStock::getMaterialType, materialType);
        }
        
        if (status != null) {
            wrapper.eq(MaterialStock::getStatus, status);
        }
        
        wrapper.orderByDesc(MaterialStock::getUpdateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public MaterialStock getStockById(Long id) {
        return getById(id);
    }
    
    @Override
    public MaterialStock getStockByMaterialId(Long materialId) {
        LambdaQueryWrapper<MaterialStock> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MaterialStock::getMaterialId, materialId);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean updateStockQuantity(Long materialId, BigDecimal quantity) {
        MaterialStock stock = getStockByMaterialId(materialId);
        if (stock == null) {
            throw new RuntimeException("物料库存不存在");
        }
        
        BigDecimal newQuantity = stock.getCurrentQuantity().add(quantity);
        if (newQuantity.compareTo(BigDecimal.ZERO) < 0) {
            throw new RuntimeException("库存不足");
        }
        
        stock.setCurrentQuantity(newQuantity);
        return updateById(stock);
    }
    
    @Override
    @Transactional
    public boolean updateStock(MaterialStock stock) {
        MaterialStock existingStock = getById(stock.getId());
        if (existingStock == null) {
            throw new RuntimeException("库存记录不存在");
        }
        
        if (stock.getMaterialName() != null) {
            existingStock.setMaterialName(stock.getMaterialName());
        }
        if (stock.getMaterialType() != null) {
            existingStock.setMaterialType(stock.getMaterialType());
        }
        if (stock.getSpecification() != null) {
            existingStock.setSpecification(stock.getSpecification());
        }
        if (stock.getUnit() != null) {
            existingStock.setUnit(stock.getUnit());
        }
        if (stock.getCurrentQuantity() != null) {
            existingStock.setCurrentQuantity(stock.getCurrentQuantity());
        }
        if (stock.getSafetyStock() != null) {
            existingStock.setSafetyStock(stock.getSafetyStock());
        }
        if (stock.getWarehouseLocation() != null) {
            existingStock.setWarehouseLocation(stock.getWarehouseLocation());
        }
        if (stock.getStatus() != null) {
            existingStock.setStatus(stock.getStatus());
        }
        if (stock.getRemark() != null) {
            existingStock.setRemark(stock.getRemark());
        }
        
        return updateById(existingStock);
    }
}
