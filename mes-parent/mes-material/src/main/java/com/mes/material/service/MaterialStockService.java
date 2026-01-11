package com.mes.material.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.MaterialStock;

public interface MaterialStockService {
    
    IPage<MaterialStock> getStockList(String materialCode, String materialName, String materialType, Integer status, Integer pageNum, Integer pageSize);
    
    MaterialStock getStockById(Long id);
    
    MaterialStock getStockByMaterialId(Long materialId);
    
    boolean updateStockQuantity(Long materialId, java.math.BigDecimal quantity);
    
    boolean updateStock(MaterialStock stock);
}
