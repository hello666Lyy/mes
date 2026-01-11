package com.mes.production.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.ProductionRecord;
import com.mes.production.mapper.ProductionRecordMapper;
import com.mes.production.service.ProductionRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class ProductionRecordServiceImpl extends ServiceImpl<ProductionRecordMapper, ProductionRecord> implements ProductionRecordService {
    
    @Override
    public IPage<ProductionRecord> getRecordList(String recordNo, String orderNo, String productName, String processName, String status, Integer pageNum, Integer pageSize) {
        Page<ProductionRecord> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ProductionRecord> wrapper = new LambdaQueryWrapper<>();
        
        if (recordNo != null && !recordNo.isEmpty()) {
            wrapper.like(ProductionRecord::getRecordNo, recordNo);
        }
        
        if (orderNo != null && !orderNo.isEmpty()) {
            wrapper.like(ProductionRecord::getOrderNo, orderNo);
        }
        
        if (productName != null && !productName.isEmpty()) {
            wrapper.like(ProductionRecord::getProductName, productName);
        }
        
        if (processName != null && !processName.isEmpty()) {
            wrapper.like(ProductionRecord::getProcessName, processName);
        }
        
        if (status != null && !status.isEmpty()) {
            wrapper.eq(ProductionRecord::getStatus, status);
        }
        
        wrapper.orderByDesc(ProductionRecord::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public ProductionRecord getRecordById(Long id) {
        return getById(id);
    }
    
    @Override
    public ProductionRecord getRecordByNo(String recordNo) {
        LambdaQueryWrapper<ProductionRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductionRecord::getRecordNo, recordNo);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createRecord(ProductionRecord record) {
        if (record.getStatus() == null) {
            record.setStatus("进行中");
        }
        if (record.getProducedQuantity() == null) {
            record.setProducedQuantity(0);
        }
        if (record.getQualifiedQuantity() == null) {
            record.setQualifiedQuantity(0);
        }
        if (record.getDefectiveQuantity() == null) {
            record.setDefectiveQuantity(0);
        }
        if (record.getQualifiedRate() == null) {
            record.setQualifiedRate(BigDecimal.ZERO);
        }
        if (record.getActualTime() == null) {
            record.setActualTime(0);
        }
        
        return save(record);
    }
    
    @Override
    @Transactional
    public boolean updateRecord(ProductionRecord record) {
        ProductionRecord existingRecord = getById(record.getId());
        if (existingRecord == null) {
            throw new RuntimeException("生产记录不存在");
        }
        
        if (record.getRecordNo() != null) {
            existingRecord.setRecordNo(record.getRecordNo());
        }
        if (record.getOrderId() != null) {
            existingRecord.setOrderId(record.getOrderId());
        }
        if (record.getOrderNo() != null) {
            existingRecord.setOrderNo(record.getOrderNo());
        }
        if (record.getProductName() != null) {
            existingRecord.setProductName(record.getProductName());
        }
        if (record.getProductCode() != null) {
            existingRecord.setProductCode(record.getProductCode());
        }
        if (record.getProcessId() != null) {
            existingRecord.setProcessId(record.getProcessId());
        }
        if (record.getProcessName() != null) {
            existingRecord.setProcessName(record.getProcessName());
        }
        if (record.getProcessCode() != null) {
            existingRecord.setProcessCode(record.getProcessCode());
        }
        if (record.getProducedQuantity() != null) {
            existingRecord.setProducedQuantity(record.getProducedQuantity());
        }
        if (record.getQualifiedQuantity() != null) {
            existingRecord.setQualifiedQuantity(record.getQualifiedQuantity());
        }
        if (record.getDefectiveQuantity() != null) {
            existingRecord.setDefectiveQuantity(record.getDefectiveQuantity());
        }
        if (record.getEquipmentId() != null) {
            existingRecord.setEquipmentId(record.getEquipmentId());
        }
        if (record.getEquipmentName() != null) {
            existingRecord.setEquipmentName(record.getEquipmentName());
        }
        if (record.getOperatorId() != null) {
            existingRecord.setOperatorId(record.getOperatorId());
        }
        if (record.getOperatorName() != null) {
            existingRecord.setOperatorName(record.getOperatorName());
        }
        if (record.getStartTime() != null) {
            existingRecord.setStartTime(record.getStartTime());
        }
        if (record.getEndTime() != null) {
            existingRecord.setEndTime(record.getEndTime());
        }
        if (record.getActualTime() != null) {
            existingRecord.setActualTime(record.getActualTime());
        }
        if (record.getStatus() != null) {
            existingRecord.setStatus(record.getStatus());
        }
        if (record.getRemark() != null) {
            existingRecord.setRemark(record.getRemark());
        }
        
        return updateById(existingRecord);
    }
    
    @Override
    @Transactional
    public boolean deleteRecord(Long id) {
        ProductionRecord record = getById(id);
        if (record == null) {
            throw new RuntimeException("生产记录不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean completeRecord(Long id) {
        ProductionRecord record = getById(id);
        if (record == null) {
            throw new RuntimeException("生产记录不存在");
        }
        if (!"进行中".equals(record.getStatus())) {
            throw new RuntimeException("只能完成进行中状态的记录");
        }
        
        record.setStatus("已完成");
        record.setEndTime(java.time.LocalDateTime.now());
        
        if (record.getStartTime() != null) {
            long minutes = java.time.Duration.between(record.getStartTime(), record.getEndTime()).toMinutes();
            record.setActualTime((int) minutes);
        }
        
        if (record.getProducedQuantity() != null && record.getProducedQuantity() > 0) {
            int total = record.getProducedQuantity();
            int qualified = record.getQualifiedQuantity() != null ? record.getQualifiedQuantity() : 0;
            BigDecimal rate = new BigDecimal(qualified)
                .multiply(new BigDecimal(100))
                .divide(new BigDecimal(total), 2, RoundingMode.HALF_UP);
            record.setQualifiedRate(rate);
        }
        
        return updateById(record);
    }
}