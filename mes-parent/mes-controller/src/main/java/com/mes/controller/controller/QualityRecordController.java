package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mes.common.entity.QualityRecord;
import com.mes.common.result.Result;
import com.mes.quality.service.QualityRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/mes/quality/record")
@CrossOrigin(origins = "*")
public class QualityRecordController {
    
    @Autowired
    private QualityRecordService qualityRecordService;
    
    @GetMapping("/list")
    public Result<IPage<QualityRecord>> getRecordList(@RequestParam(required = false) String recordNo,
                                                        @RequestParam(required = false) String inspectionNo,
                                                        @RequestParam(required = false) String inspectionName,
                                                        @RequestParam(required = false) String qualifiedStatus,
                                                        @RequestParam(required = false) String inspectionResult,
                                                        @RequestParam(required = false) String relatedOrderNo,
                                                        @RequestParam(required = false) String materialCode,
                                                        @RequestParam(defaultValue = "1") Integer pageNum,
                                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<QualityRecord> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<QualityRecord> wrapper = new LambdaQueryWrapper<>();
        
        if (recordNo != null && !recordNo.isEmpty()) {
            wrapper.like(QualityRecord::getRecordNo, recordNo);
        }
        if (inspectionNo != null && !inspectionNo.isEmpty()) {
            wrapper.like(QualityRecord::getInspectionNo, inspectionNo);
        }
        if (inspectionName != null && !inspectionName.isEmpty()) {
            wrapper.like(QualityRecord::getInspectionName, inspectionName);
        }
        if (qualifiedStatus != null && !qualifiedStatus.isEmpty()) {
            wrapper.eq(QualityRecord::getQualifiedStatus, qualifiedStatus);
        }
        if (inspectionResult != null && !inspectionResult.isEmpty()) {
            wrapper.eq(QualityRecord::getInspectionResult, inspectionResult);
        }
        if (relatedOrderNo != null && !relatedOrderNo.isEmpty()) {
            wrapper.like(QualityRecord::getRelatedOrderNo, relatedOrderNo);
        }
        if (materialCode != null && !materialCode.isEmpty()) {
            wrapper.like(QualityRecord::getMaterialCode, materialCode);
        }
        
        wrapper.orderByDesc(QualityRecord::getCreateTime);
        IPage<QualityRecord> result = qualityRecordService.page(page, wrapper);
        return Result.success(result);
    }
    
    @GetMapping("/{id}")
    public Result<QualityRecord> getRecordById(@PathVariable Long id) {
        QualityRecord record = qualityRecordService.getById(id);
        return Result.success(record);
    }
    
    @GetMapping("/no/{recordNo}")
    public Result<QualityRecord> getRecordByNo(@PathVariable String recordNo) {
        LambdaQueryWrapper<QualityRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualityRecord::getRecordNo, recordNo);
        QualityRecord record = qualityRecordService.getOne(wrapper);
        return Result.success(record);
    }
    
    @PostMapping
    public Result<QualityRecord> createRecord(@RequestBody QualityRecord record) {
        if (record.getRecordNo() == null || record.getRecordNo().isEmpty()) {
            record.setRecordNo(qualityRecordService.generateRecordNo());
        }
        if (record.getRecordDate() == null) {
            record.setRecordDate(LocalDate.now());
        }
        qualityRecordService.save(record);
        return Result.success(record);
    }
    
    @PutMapping
    public Result<QualityRecord> updateRecord(@RequestBody QualityRecord record) {
        qualityRecordService.updateById(record);
        return Result.success(record);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteRecord(@PathVariable Long id) {
        qualityRecordService.removeById(id);
        return Result.success();
    }
    
    @GetMapping("/statistics")
    public Result<Object> getStatistics() {
        long totalCount = qualityRecordService.count();
        long qualifiedCount = qualityRecordService.countByQualifiedStatus("合格");
        long unqualifiedCount = qualityRecordService.countByQualifiedStatus("不合格");
        long passedCount = qualityRecordService.countByInspectionResult("合格");
        long failedCount = qualityRecordService.countByInspectionResult("不合格");
        
        return Result.success(new Object() {
            public final long total = totalCount;
            public final long qualified = qualifiedCount;
            public final long unqualified = unqualifiedCount;
            public final long passed = passedCount;
            public final long failed = failedCount;
            public final double qualifiedRate = totalCount > 0 ? (double) qualifiedCount / totalCount * 100 : 0;
        });
    }
    
    @GetMapping("/inspection/{inspectionNo}")
    public Result<List<QualityRecord>> getRecordsByInspectionNo(@PathVariable String inspectionNo) {
        List<QualityRecord> records = qualityRecordService.findByInspectionNo(inspectionNo);
        return Result.success(records);
    }
    
    @GetMapping("/order/{orderNo}")
    public Result<List<QualityRecord>> getRecordsByOrderNo(@PathVariable String orderNo) {
        List<QualityRecord> records = qualityRecordService.findByRelatedOrderNo(orderNo);
        return Result.success(records);
    }
    
    @GetMapping("/material/{materialCode}")
    public Result<List<QualityRecord>> getRecordsByMaterialCode(@PathVariable String materialCode) {
        List<QualityRecord> records = qualityRecordService.findByMaterialCode(materialCode);
        return Result.success(records);
    }
}
