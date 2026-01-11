package com.mes.report.service.impl;

import com.mes.report.mapper.ReportMapper;
import com.mes.report.service.ReportService;
import com.mes.report.vo.EquipmentReportVO;
import com.mes.report.vo.ProductionReportVO;
import com.mes.report.vo.QualityReportVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService {

    @Autowired
    private ReportMapper reportMapper;

    @Override
    public List<ProductionReportVO> getProductionReport() {
        return reportMapper.getProductionReport();
    }

    @Override
    public QualityReportVO getQualityReport() {
        List<QualityReportVO> qualityReportList = reportMapper.getQualityReport();
        QualityReportVO summary = new QualityReportVO();
        int totalCount = 0;
        int qualifiedCount = 0;
        int unqualifiedCount = 0;
        for (QualityReportVO vo : qualityReportList) {
            totalCount += vo.getTotalCount();
            qualifiedCount += vo.getQualifiedCount();
            unqualifiedCount += vo.getUnqualifiedCount();
        }
        summary.setTotalCount(totalCount);
        summary.setQualifiedCount(qualifiedCount);
        summary.setUnqualifiedCount(unqualifiedCount);
        if (totalCount > 0) {
            summary.setQualifiedRate(java.math.BigDecimal.valueOf(qualifiedCount * 100.0 / totalCount).setScale(2, java.math.RoundingMode.HALF_UP));
        } else {
            summary.setQualifiedRate(java.math.BigDecimal.ZERO);
        }
        return summary;
    }

    @Override
    public EquipmentReportVO getEquipmentReport() {
        List<EquipmentReportVO> equipmentReportList = reportMapper.getEquipmentReport();
        EquipmentReportVO summary = new EquipmentReportVO();
        int totalCount = 0;
        int normalCount = 0;
        int maintenanceCount = 0;
        int faultCount = 0;
        for (EquipmentReportVO vo : equipmentReportList) {
            totalCount += vo.getTotalCount();
            normalCount += vo.getNormalCount();
            maintenanceCount += vo.getMaintenanceCount();
            faultCount += vo.getFaultCount();
        }
        summary.setTotalCount(totalCount);
        summary.setNormalCount(normalCount);
        summary.setMaintenanceCount(maintenanceCount);
        summary.setFaultCount(faultCount);
        if (totalCount > 0) {
            summary.setUtilizationRate(normalCount * 100.0 / totalCount);
        } else {
            summary.setUtilizationRate(0.0);
        }
        return summary;
    }

    @Override
    public Map<String, Object> getInspectionTypeStats() {
        List<Map<String, Object>> stats = reportMapper.getInspectionTypeStats();
        Map<String, Object> result = new HashMap<>();
        for (Map<String, Object> map : stats) {
            String type = (String) map.get("inspectionType");
            Integer count = ((Number) map.get("count")).intValue();
            result.put(type, count);
        }
        result.put("来料检验", result.getOrDefault("来料检验", 0));
        result.put("过程检验", result.getOrDefault("过程检验", 0));
        result.put("成品检验", result.getOrDefault("成品检验", 0));
        result.put("出货检验", result.getOrDefault("出货检验", 0));
        return result;
    }

    @Override
    public Map<String, Object> getMonthlyQualifiedRate() {
        List<Map<String, Object>> stats = reportMapper.getMonthlyQualifiedRate();
        Map<String, Object> result = new HashMap<>();
        Map<String, Double> monthRateMap = new HashMap<>();
        for (Map<String, Object> map : stats) {
            String month = (String) map.get("month");
            Double rate = ((Number) map.get("qualifiedRate")).doubleValue();
            monthRateMap.put(month, rate);
        }
        result.put("months", monthRateMap);
        return result;
    }
}
