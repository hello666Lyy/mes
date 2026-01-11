package com.mes.report.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.mes.report.vo.ProductionReportVO;
import com.mes.report.vo.QualityReportVO;
import com.mes.report.vo.EquipmentReportVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface ReportMapper extends BaseMapper<Object> {

    @Select("SELECT po.order_no AS orderNo, po.product_name AS productName, po.plan_quantity AS totalQuantity, " +
            "SUM(CASE WHEN pr.status = '已完成' THEN 1 ELSE 0 END) AS completedQuantity, " +
            "SUM(CASE WHEN pr.status = '进行中' THEN 1 ELSE 0 END) AS inProgressQuantity, " +
            "SUM(CASE WHEN pr.status = '待生产' THEN 1 ELSE 0 END) AS pendingQuantity, " +
            "ROUND(SUM(CASE WHEN pr.status = '已完成' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS completionRate, " +
            "po.status AS status, po.plan_start_date AS startDate, po.plan_end_date AS endDate " +
            "FROM mes_production_order po " +
            "LEFT JOIN mes_production_record pr ON po.order_no = pr.order_no " +
            "GROUP BY po.order_no, po.product_name, po.plan_quantity, po.status, po.plan_start_date, po.plan_end_date")
    List<ProductionReportVO> getProductionReport();

    @Select("SELECT qi.inspection_no AS inspectionNo, qi.inspection_name AS inspectionName, qi.inspection_type AS inspectionType, " +
            "qi.material_name AS materialName, COUNT(*) AS totalCount, " +
            "SUM(CASE WHEN qi.inspection_result = '合格' THEN 1 ELSE 0 END) AS qualifiedCount, " +
            "SUM(CASE WHEN qi.inspection_result = '不合格' THEN 1 ELSE 0 END) AS unqualifiedCount, " +
            "ROUND(SUM(CASE WHEN qi.inspection_result = '合格' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS qualifiedRate, " +
            "qi.inspection_date AS inspectionDate " +
            "FROM mes_quality_inspection qi " +
            "WHERE qi.inspection_result IS NOT NULL AND qi.inspection_result != '' " +
            "GROUP BY qi.inspection_no, qi.inspection_name, qi.inspection_type, qi.material_name, qi.inspection_date")
    List<QualityReportVO> getQualityReport();

    @Select("SELECT e.equipment_code AS equipmentCode, e.equipment_name AS equipmentName, e.equipment_type AS equipmentType, " +
            "COUNT(*) AS totalCount, " +
            "SUM(CASE WHEN e.status = '正常' THEN 1 ELSE 0 END) AS normalCount, " +
            "SUM(CASE WHEN e.status = '维护中' THEN 1 ELSE 0 END) AS maintenanceCount, " +
            "SUM(CASE WHEN e.status = '故障' THEN 1 ELSE 0 END) AS faultCount, " +
            "e.status AS status, " +
            "ROUND(SUM(CASE WHEN e.status = '正常' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS utilizationRate " +
            "FROM mes_equipment e " +
            "GROUP BY e.equipment_code, e.equipment_name, e.equipment_type, e.status")
    List<EquipmentReportVO> getEquipmentReport();

    @Select("SELECT inspection_type AS inspectionType, COUNT(*) AS count " +
            "FROM mes_quality_inspection " +
            "GROUP BY inspection_type")
    List<Map<String, Object>> getInspectionTypeStats();

    @Select("SELECT DATE_FORMAT(inspection_date, '%Y-%m') AS month, " +
            "ROUND(SUM(CASE WHEN inspection_result = '合格' THEN 1 ELSE 0 END) * 100.0 / COUNT(*), 2) AS qualifiedRate " +
            "FROM mes_quality_inspection " +
            "WHERE inspection_result IS NOT NULL AND inspection_result != '' " +
            "GROUP BY DATE_FORMAT(inspection_date, '%Y-%m') " +
            "ORDER BY month")
    List<Map<String, Object>> getMonthlyQualifiedRate();
}
