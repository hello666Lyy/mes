package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.mes.common.entity.QualityInspection;
import com.mes.common.result.Result;
import com.mes.quality.service.QualityInspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/mes/quality/inspection")
@CrossOrigin(origins = "*")
public class QualityInspectionController {
    
    @Autowired
    private QualityInspectionService qualityInspectionService;
    
    @GetMapping("/list")
    public Result<IPage<QualityInspection>> getInspectionList(@RequestParam(required = false) String inspectionNo,
                                                                @RequestParam(required = false) String inspectionName,
                                                                @RequestParam(required = false) String inspectionType,
                                                                @RequestParam(required = false) String inspectionResult,
                                                                @RequestParam(required = false) String status,
                                                                @RequestParam(required = false) String relatedOrderNo,
                                                                @RequestParam(required = false) String materialCode,
                                                                @RequestParam(defaultValue = "1") Integer pageNum,
                                                                @RequestParam(defaultValue = "10") Integer pageSize) {
        Page<QualityInspection> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<QualityInspection> wrapper = new LambdaQueryWrapper<>();
        
        if (inspectionNo != null && !inspectionNo.isEmpty()) {
            wrapper.like(QualityInspection::getInspectionNo, inspectionNo);
        }
        if (inspectionName != null && !inspectionName.isEmpty()) {
            wrapper.like(QualityInspection::getInspectionName, inspectionName);
        }
        if (inspectionType != null && !inspectionType.isEmpty()) {
            wrapper.eq(QualityInspection::getInspectionType, inspectionType);
        }
        if (inspectionResult != null && !inspectionResult.isEmpty()) {
            wrapper.eq(QualityInspection::getInspectionResult, inspectionResult);
        }
        if (status != null && !status.isEmpty()) {
            wrapper.eq(QualityInspection::getStatus, status);
        }
        if (relatedOrderNo != null && !relatedOrderNo.isEmpty()) {
            wrapper.like(QualityInspection::getRelatedOrderNo, relatedOrderNo);
        }
        if (materialCode != null && !materialCode.isEmpty()) {
            wrapper.like(QualityInspection::getMaterialCode, materialCode);
        }
        
        wrapper.orderByDesc(QualityInspection::getCreateTime);
        IPage<QualityInspection> result = qualityInspectionService.page(page, wrapper);
        return Result.success(result);
    }
    
    @GetMapping("/{id}")
    public Result<QualityInspection> getInspectionById(@PathVariable Long id) {
        QualityInspection inspection = qualityInspectionService.getById(id);
        return Result.success(inspection);
    }
    
    @GetMapping("/no/{inspectionNo}")
    public Result<QualityInspection> getInspectionByNo(@PathVariable String inspectionNo) {
        LambdaQueryWrapper<QualityInspection> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(QualityInspection::getInspectionNo, inspectionNo);
        QualityInspection inspection = qualityInspectionService.getOne(wrapper);
        return Result.success(inspection);
    }
    
    @PostMapping
    public Result<QualityInspection> createInspection(@RequestBody QualityInspection inspection) {
        if (inspection.getInspectionNo() == null || inspection.getInspectionNo().isEmpty()) {
            inspection.setInspectionNo(qualityInspectionService.generateInspectionNo());
        }
        if (inspection.getInspectionDate() == null) {
            inspection.setInspectionDate(LocalDate.now());
        }
        if (inspection.getStatus() == null || inspection.getStatus().isEmpty()) {
            inspection.setStatus("待检验");
        }
        qualityInspectionService.save(inspection);
        return Result.success(inspection);
    }
    
    @PutMapping
    public Result<QualityInspection> updateInspection(@RequestBody QualityInspection inspection) {
        qualityInspectionService.updateById(inspection);
        return Result.success(inspection);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteInspection(@PathVariable Long id) {
        qualityInspectionService.removeById(id);
        return Result.success();
    }
    
    @GetMapping("/statistics")
    public Result<Object> getStatistics() {
        long totalCount = qualityInspectionService.count();
        long qualifiedCount = qualityInspectionService.countByResult("合格");
        long unqualifiedCount = qualityInspectionService.countByResult("不合格");
        long pendingCount = qualityInspectionService.countByStatus("待检验");
        long completedCount = qualityInspectionService.countByStatus("已完成");
        
        return Result.success(new Object() {
            public final long total = totalCount;
            public final long qualified = qualifiedCount;
            public final long unqualified = unqualifiedCount;
            public final long pending = pendingCount;
            public final long completed = completedCount;
            public final double qualifiedRate = totalCount > 0 ? (double) qualifiedCount / totalCount * 100 : 0;
        });
    }
    
    @GetMapping("/order/{orderNo}")
    public Result<List<QualityInspection>> getInspectionsByOrderNo(@PathVariable String orderNo) {
        List<QualityInspection> inspections = qualityInspectionService.findByRelatedOrderNo(orderNo);
        return Result.success(inspections);
    }
    
    @GetMapping("/material/{materialCode}")
    public Result<List<QualityInspection>> getInspectionsByMaterialCode(@PathVariable String materialCode) {
        List<QualityInspection> inspections = qualityInspectionService.findByMaterialCode(materialCode);
        return Result.success(inspections);
    }
}
