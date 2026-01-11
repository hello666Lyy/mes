package com.mes.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.ProductionRecord;

public interface ProductionRecordService {
    
    IPage<ProductionRecord> getRecordList(String recordNo, String orderNo, String productName, String processName, String status, Integer pageNum, Integer pageSize);
    
    ProductionRecord getRecordById(Long id);
    
    ProductionRecord getRecordByNo(String recordNo);
    
    boolean createRecord(ProductionRecord record);
    
    boolean updateRecord(ProductionRecord record);
    
    boolean deleteRecord(Long id);
    
    boolean completeRecord(Long id);
}