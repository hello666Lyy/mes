package com.mes.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.ProductionProcess;

public interface ProductionProcessService {
    
    IPage<ProductionProcess> getProcessList(String processCode, String processName, String processType, String status, Integer pageNum, Integer pageSize);
    
    ProductionProcess getProcessById(Long id);
    
    ProductionProcess getProcessByCode(String processCode);
    
    boolean createProcess(ProductionProcess process);
    
    boolean updateProcess(ProductionProcess process);
    
    boolean deleteProcess(Long id);
}