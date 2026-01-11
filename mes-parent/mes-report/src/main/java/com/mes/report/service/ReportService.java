package com.mes.report.service;

import com.mes.report.vo.ProductionReportVO;
import com.mes.report.vo.QualityReportVO;
import com.mes.report.vo.EquipmentReportVO;

import java.util.List;
import java.util.Map;

public interface ReportService {

    List<ProductionReportVO> getProductionReport();

    QualityReportVO getQualityReport();

    EquipmentReportVO getEquipmentReport();

    Map<String, Object> getInspectionTypeStats();

    Map<String, Object> getMonthlyQualifiedRate();
}
