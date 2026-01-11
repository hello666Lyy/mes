package com.mes.material.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.MaterialOutbound;
import com.mes.material.mapper.MaterialOutboundMapper;
import com.mes.material.service.MaterialOutboundService;
import com.mes.material.service.MaterialStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class MaterialOutboundServiceImpl extends ServiceImpl<MaterialOutboundMapper, MaterialOutbound> implements MaterialOutboundService {
    
    @Autowired
    private MaterialStockService materialStockService;
    
    @Override
    public IPage<MaterialOutbound> getOutboundList(String materialCode, String materialName, String outboundNo, Integer status, Integer pageNum, Integer pageSize) {
        Page<MaterialOutbound> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<MaterialOutbound> wrapper = new LambdaQueryWrapper<>();
        
        if (materialCode != null && !materialCode.isEmpty()) {
            wrapper.like(MaterialOutbound::getMaterialCode, materialCode);
        }
        
        if (materialName != null && !materialName.isEmpty()) {
            wrapper.like(MaterialOutbound::getMaterialName, materialName);
        }
        
        if (outboundNo != null && !outboundNo.isEmpty()) {
            wrapper.eq(MaterialOutbound::getOutboundNo, outboundNo);
        }
        
        if (status != null) {
            wrapper.eq(MaterialOutbound::getStatus, status);
        }
        
        wrapper.orderByDesc(MaterialOutbound::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public MaterialOutbound getOutboundById(Long id) {
        return getById(id);
    }
    
    @Override
    public MaterialOutbound getOutboundByNo(String outboundNo) {
        LambdaQueryWrapper<MaterialOutbound> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MaterialOutbound::getOutboundNo, outboundNo);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createOutbound(MaterialOutbound outbound) {
        if (outbound.getOutboundNo() == null || outbound.getOutboundNo().isEmpty()) {
            LocalDate today = LocalDate.now();
            String dateStr = today.format(DateTimeFormatter.ofPattern("yyyyMMdd"));
            long count = count() + 1;
            outbound.setOutboundNo("OUT" + dateStr + String.format("%04d", count));
        }
        
        if (outbound.getOutboundDate() == null) {
            outbound.setOutboundDate(LocalDate.now());
        }
        
        if (outbound.getStatus() == null) {
            outbound.setStatus(1);
        }
        
        if (outbound.getTotalPrice() == null) {
            BigDecimal quantity = outbound.getOutboundQuantity();
            BigDecimal price = outbound.getUnitPrice();
            if (quantity != null && price != null) {
                outbound.setTotalPrice(quantity.multiply(price));
            } else {
                outbound.setTotalPrice(BigDecimal.ZERO);
            }
        }
        
        boolean result = save(outbound);
        
        if (result && outbound.getStatus() == 1) {
            materialStockService.updateStockQuantity(outbound.getMaterialId(), outbound.getOutboundQuantity().negate());
        }
        
        return result;
    }
    
    @Override
    @Transactional
    public boolean updateOutbound(MaterialOutbound outbound) {
        MaterialOutbound existingOutbound = getById(outbound.getId());
        if (existingOutbound == null) {
            throw new RuntimeException("出库单不存在");
        }
        
        if (outbound.getMaterialName() != null) {
            existingOutbound.setMaterialName(outbound.getMaterialName());
        }
        if (outbound.getMaterialType() != null) {
            existingOutbound.setMaterialType(outbound.getMaterialType());
        }
        if (outbound.getSpecification() != null) {
            existingOutbound.setSpecification(outbound.getSpecification());
        }
        if (outbound.getUnit() != null) {
            existingOutbound.setUnit(outbound.getUnit());
        }
        if (outbound.getOutboundQuantity() != null) {
            existingOutbound.setOutboundQuantity(outbound.getOutboundQuantity());
        }
        if (outbound.getUnitPrice() != null) {
            existingOutbound.setUnitPrice(outbound.getUnitPrice());
        }
        if (outbound.getTotalPrice() != null) {
            existingOutbound.setTotalPrice(outbound.getTotalPrice());
        }
        if (outbound.getReceiver() != null) {
            existingOutbound.setReceiver(outbound.getReceiver());
        }
        if (outbound.getOutboundDate() != null) {
            existingOutbound.setOutboundDate(outbound.getOutboundDate());
        }
        if (outbound.getOutboundType() != null) {
            existingOutbound.setOutboundType(outbound.getOutboundType());
        }
        if (outbound.getOperator() != null) {
            existingOutbound.setOperator(outbound.getOperator());
        }
        if (outbound.getRemark() != null) {
            existingOutbound.setRemark(outbound.getRemark());
        }
        
        return updateById(existingOutbound);
    }
    
    @Override
    @Transactional
    public boolean deleteOutbound(Long id) {
        MaterialOutbound outbound = getById(id);
        if (outbound == null) {
            throw new RuntimeException("出库单不存在");
        }
        
        if (outbound.getStatus() == 1) {
            materialStockService.updateStockQuantity(outbound.getMaterialId(), outbound.getOutboundQuantity());
        }
        
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean cancelOutbound(Long id) {
        MaterialOutbound outbound = getById(id);
        if (outbound == null) {
            throw new RuntimeException("出库单不存在");
        }
        
        if (outbound.getStatus() == 0) {
            throw new RuntimeException("出库单已取消");
        }
        
        materialStockService.updateStockQuantity(outbound.getMaterialId(), outbound.getOutboundQuantity());
        
        outbound.setStatus(0);
        return updateById(outbound);
    }
    
    @Override
    public long countByDate(LocalDate date) {
        LambdaQueryWrapper<MaterialOutbound> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MaterialOutbound::getOutboundDate, date);
        wrapper.eq(MaterialOutbound::getStatus, 1);
        return count(wrapper);
    }
}
