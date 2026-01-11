package com.mes.production.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.ProductionProcess;
import com.mes.production.mapper.ProductionProcessMapper;
import com.mes.production.service.ProductionProcessService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductionProcessServiceImpl extends ServiceImpl<ProductionProcessMapper, ProductionProcess> implements ProductionProcessService {
    
    @Override
    public IPage<ProductionProcess> getProcessList(String processCode, String processName, String processType, String status, Integer pageNum, Integer pageSize) {
        Page<ProductionProcess> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ProductionProcess> wrapper = new LambdaQueryWrapper<>();
        
        if (processCode != null && !processCode.isEmpty()) {
            wrapper.like(ProductionProcess::getProcessCode, processCode);
        }
        
        if (processName != null && !processName.isEmpty()) {
            wrapper.like(ProductionProcess::getProcessName, processName);
        }
        
        if (processType != null && !processType.isEmpty()) {
            wrapper.eq(ProductionProcess::getProcessType, processType);
        }
        
        if (status != null && !status.isEmpty()) {
            wrapper.eq(ProductionProcess::getStatus, status);
        }
        
        wrapper.orderByAsc(ProductionProcess::getSequence);
        wrapper.orderByDesc(ProductionProcess::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public ProductionProcess getProcessById(Long id) {
        return getById(id);
    }
    
    @Override
    public ProductionProcess getProcessByCode(String processCode) {
        LambdaQueryWrapper<ProductionProcess> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductionProcess::getProcessCode, processCode);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createProcess(ProductionProcess process) {
        if (process.getStatus() == null) {
            process.setStatus("启用");
        }
        if (process.getSequence() == null) {
            process.setSequence(0);
        }
        if (process.getStandardTime() == null) {
            process.setStandardTime(0);
        }
        if (process.getStandardCost() == null) {
            process.setStandardCost(java.math.BigDecimal.ZERO);
        }
        
        return save(process);
    }
    
    @Override
    @Transactional
    public boolean updateProcess(ProductionProcess process) {
        ProductionProcess existingProcess = getById(process.getId());
        if (existingProcess == null) {
            throw new RuntimeException("工序不存在");
        }
        
        if (process.getProcessCode() != null) {
            existingProcess.setProcessCode(process.getProcessCode());
        }
        if (process.getProcessName() != null) {
            existingProcess.setProcessName(process.getProcessName());
        }
        if (process.getProcessType() != null) {
            existingProcess.setProcessType(process.getProcessType());
        }
        if (process.getProductType() != null) {
            existingProcess.setProductType(process.getProductType());
        }
        if (process.getSequence() != null) {
            existingProcess.setSequence(process.getSequence());
        }
        if (process.getEquipmentId() != null) {
            existingProcess.setEquipmentId(process.getEquipmentId());
        }
        if (process.getEquipmentName() != null) {
            existingProcess.setEquipmentName(process.getEquipmentName());
        }
        if (process.getStandardTime() != null) {
            existingProcess.setStandardTime(process.getStandardTime());
        }
        if (process.getStandardCost() != null) {
            existingProcess.setStandardCost(process.getStandardCost());
        }
        if (process.getQualityStandard() != null) {
            existingProcess.setQualityStandard(process.getQualityStandard());
        }
        if (process.getOperationGuide() != null) {
            existingProcess.setOperationGuide(process.getOperationGuide());
        }
        if (process.getStatus() != null) {
            existingProcess.setStatus(process.getStatus());
        }
        if (process.getRemark() != null) {
            existingProcess.setRemark(process.getRemark());
        }
        
        return updateById(existingProcess);
    }
    
    @Override
    @Transactional
    public boolean deleteProcess(Long id) {
        ProductionProcess process = getById(id);
        if (process == null) {
            throw new RuntimeException("工序不存在");
        }
        return removeById(id);
    }
}