package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.ProductionRecord;
import com.mes.common.result.Result;
import com.mes.production.service.ProductionRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/production/record")
@CrossOrigin(origins = "*")
public class ProductionRecordController {
    
    @Autowired
    private ProductionRecordService productionRecordService;
    
    @GetMapping("/list")
    public Result<IPage<ProductionRecord>> getRecordList(@RequestParam(required = false) String recordNo,
                                                             @RequestParam(required = false) String orderNo,
                                                             @RequestParam(required = false) String productName,
                                                             @RequestParam(required = false) String processName,
                                                             @RequestParam(required = false) String status,
                                                             @RequestParam(defaultValue = "1") Integer pageNum,
                                                             @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<ProductionRecord> page = productionRecordService.getRecordList(recordNo, orderNo, productName, processName, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<ProductionRecord> getRecordById(@PathVariable Long id) {
        ProductionRecord record = productionRecordService.getRecordById(id);
        return Result.success(record);
    }
    
    @GetMapping("/no/{recordNo}")
    public Result<ProductionRecord> getRecordByNo(@PathVariable String recordNo) {
        ProductionRecord record = productionRecordService.getRecordByNo(recordNo);
        return Result.success(record);
    }
    
    @PostMapping
    public Result<ProductionRecord> createRecord(@RequestBody ProductionRecord record) {
        productionRecordService.createRecord(record);
        return Result.success(record);
    }
    
    @PutMapping
    public Result<ProductionRecord> updateRecord(@RequestBody ProductionRecord record) {
        productionRecordService.updateRecord(record);
        return Result.success(record);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteRecord(@PathVariable Long id) {
        productionRecordService.deleteRecord(id);
        return Result.success();
    }
    
    @PutMapping("/complete/{id}")
    public Result<Void> completeRecord(@PathVariable Long id) {
        productionRecordService.completeRecord(id);
        return Result.success();
    }
}
