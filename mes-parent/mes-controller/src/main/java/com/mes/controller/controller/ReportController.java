package com.mes.controller.controller;

import com.mes.common.result.Result;
import com.mes.report.service.ReportService;
import com.mes.report.vo.EquipmentReportVO;
import com.mes.report.vo.ProductionReportVO;
import com.mes.report.vo.QualityReportVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mes/report")
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/production")
    public Result<List<ProductionReportVO>> getProductionReport() {
        List<ProductionReportVO> data = reportService.getProductionReport();
        return Result.success(data);
    }

    @GetMapping("/quality")
    public Result<QualityReportVO> getQualityReport() {
        QualityReportVO data = reportService.getQualityReport();
        return Result.success(data);
    }

    @GetMapping("/equipment")
    public Result<EquipmentReportVO> getEquipmentReport() {
        EquipmentReportVO data = reportService.getEquipmentReport();
        return Result.success(data);
    }

    @GetMapping("/inspection-type")
    public Result<Map<String, Object>> getInspectionTypeStats() {
        Map<String, Object> data = reportService.getInspectionTypeStats();
        return Result.success(data);
    }

    @GetMapping("/monthly-qualified-rate")
    public Result<Map<String, Object>> getMonthlyQualifiedRate() {
        Map<String, Object> data = reportService.getMonthlyQualifiedRate();
        return Result.success(data);
    }
}
