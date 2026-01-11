package com.mes.material.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.MaterialInbound;
import com.mes.material.mapper.MaterialInboundMapper;
import com.mes.material.service.MaterialInboundService;
import com.mes.material.service.MaterialStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class MaterialInboundServiceImpl extends ServiceImpl<MaterialInboundMapper, MaterialInbound> implements MaterialInboundService {
    
    @Autowired
    private MaterialStockService materialStockService;
    
    @Override
    public IPage<MaterialInbound> getInboundList(String materialCode, String materialName, String inboundNo, Integer status, Integer pageNum, Integer pageSize) {
        Page<MaterialInbound> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<MaterialInbound> wrapper = new LambdaQueryWrapper<>();
        
        if (materialCode != null && !materialCode.isEmpty()) {
            wrapper.like(MaterialInbound::getMaterialCode, materialCode);
        }
        
        if (materialName != null && !materialName.isEmpty()) {
            wrapper.like(MaterialInbound::getMaterialName, materialName);
        }
        
        if (inboundNo != null && !inboundNo.isEmpty()) {
            wrapper.eq(MaterialInbound::getInboundNo, inboundNo);
        }
        
        if (status != null) {
            wrapper.eq(MaterialInbound::getStatus, status);
        }
        
        wrapper.orderByDesc(MaterialInbound::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public MaterialInbound getInboundById(Long id) {
        return getById(id);
    }
    
    @Override
    public MaterialInbound getInboundByNo(String inboundNo) {
        LambdaQueryWrapper<MaterialInbound> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MaterialInbound::getInboundNo, inboundNo);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createInbound(MaterialInbound inbound) {
        if (inbound.getInboundNo() == null || inbound.getInboundNo().isEmpty()) {
            LocalDate today = LocalDate.now();
            String dateStr = today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            long count = count() + 1;
            inbound.setInboundNo("IN" + dateStr + String.format("%04d", count));
        }
        
        if (inbound.getInboundDate() == null) {
            inbound.setInboundDate(LocalDate.now());
        }
        
        if (inbound.getStatus() == null) {
            inbound.setStatus(1);
        }
        
        if (inbound.getTotalPrice() == null) {
            BigDecimal quantity = inbound.getInboundQuantity();
            BigDecimal price = inbound.getUnitPrice();
            if (quantity != null && price != null) {
                inbound.setTotalPrice(quantity.multiply(price));
            } else {
                inbound.setTotalPrice(BigDecimal.ZERO);
            }
        }
        
        boolean result = save(inbound);
        
        if (result && inbound.getStatus() == 1) {
            materialStockService.updateStockQuantity(inbound.getMaterialId(), inbound.getInboundQuantity());
        }
        
        return result;
    }
    
    @Override
    @Transactional
    public boolean updateInbound(MaterialInbound inbound) {
        MaterialInbound existingInbound = getById(inbound.getId());
        if (existingInbound == null) {
            throw new RuntimeException("入库单不存在");
        }
        
        if (inbound.getMaterialName() != null) {
            existingInbound.setMaterialName(inbound.getMaterialName());
        }
        if (inbound.getMaterialType() != null) {
            existingInbound.setMaterialType(inbound.getMaterialType());
        }
        if (inbound.getSpecification() != null) {
            existingInbound.setSpecification(inbound.getSpecification());
        }
        if (inbound.getUnit() != null) {
            existingInbound.setUnit(inbound.getUnit());
        }
        if (inbound.getInboundQuantity() != null) {
            existingInbound.setInboundQuantity(inbound.getInboundQuantity());
        }
        if (inbound.getUnitPrice() != null) {
            existingInbound.setUnitPrice(inbound.getUnitPrice());
        }
        if (inbound.getTotalPrice() != null) {
            existingInbound.setTotalPrice(inbound.getTotalPrice());
        }
        if (inbound.getSupplier() != null) {
            existingInbound.setSupplier(inbound.getSupplier());
        }
        if (inbound.getInboundDate() != null) {
            existingInbound.setInboundDate(inbound.getInboundDate());
        }
        if (inbound.getInboundType() != null) {
            existingInbound.setInboundType(inbound.getInboundType());
        }
        if (inbound.getOperator() != null) {
            existingInbound.setOperator(inbound.getOperator());
        }
        if (inbound.getRemark() != null) {
            existingInbound.setRemark(inbound.getRemark());
        }
        
        return updateById(existingInbound);
    }
    
    @Override
    @Transactional
    public boolean deleteInbound(Long id) {
        MaterialInbound inbound = getById(id);
        if (inbound == null) {
            throw new RuntimeException("入库单不存在");
        }
        
        if (inbound.getStatus() == 1) {
            materialStockService.updateStockQuantity(inbound.getMaterialId(), inbound.getInboundQuantity().negate());
        }
        
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean cancelInbound(Long id) {
        MaterialInbound inbound = getById(id);
        if (inbound == null) {
            throw new RuntimeException("入库单不存在");
        }
        
        if (inbound.getStatus() == 0) {
            throw new RuntimeException("入库单已取消");
        }
        
        materialStockService.updateStockQuantity(inbound.getMaterialId(), inbound.getInboundQuantity().negate());
        
        inbound.setStatus(0);
        return updateById(inbound);
    }
    
    @Override
    public long countByDate(LocalDate date) {
        LambdaQueryWrapper<MaterialInbound> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MaterialInbound::getInboundDate, date);
        wrapper.eq(MaterialInbound::getStatus, 1);
        return count(wrapper);
    }
}
