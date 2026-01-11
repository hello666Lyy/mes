package com.mes.system.dashboard.service.impl;

import com.mes.common.vo.DashboardStatsVO;
import com.mes.system.dashboard.service.DashboardService;
import com.mes.equipment.service.EquipmentService;
import com.mes.equipment.service.EquipmentFaultService;
import com.mes.equipment.service.EquipmentMaintenanceService;
import com.mes.equipment.service.EquipmentInspectionService;
import com.mes.production.service.ProductionOrderService;
import com.mes.material.service.MaterialService;
import com.mes.material.service.MaterialInboundService;
import com.mes.material.service.MaterialOutboundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class DashboardServiceImpl implements DashboardService {
    
    @Autowired
    private EquipmentService equipmentService;
    
    @Autowired
    private EquipmentFaultService equipmentFaultService;
    
    @Autowired
    private EquipmentMaintenanceService equipmentMaintenanceService;
    
    @Autowired
    private ProductionOrderService productionOrderService;
    
    @Autowired
    private MaterialService materialService;
    
    @Autowired
    private MaterialInboundService materialInboundService;
    
    @Autowired
    private MaterialOutboundService materialOutboundService;
    
    @Autowired
    private EquipmentInspectionService equipmentInspectionService;
    
    @Override
    public DashboardStatsVO getDashboardStats() {
        DashboardStatsVO stats = new DashboardStatsVO();
        
        LocalDate today = LocalDate.now();
        
        stats.setTotalEquipment((int) equipmentService.count());
        stats.setRunningEquipment((int) equipmentService.countByStatus("运行中"));
        stats.setFaultEquipment((int) equipmentFaultService.count());
        stats.setMaintenanceEquipment((int) equipmentMaintenanceService.count());
        
        stats.setTotalProductionOrders((int) productionOrderService.count());
        stats.setInProgressOrders((int) productionOrderService.countByStatus("生产中"));
        stats.setCompletedOrders((int) productionOrderService.countByStatus("已完成"));
        stats.setDelayedOrders((int) productionOrderService.countDelayedOrders());
        
        stats.setTotalMaterials((int) materialService.count());
        stats.setLowStockMaterials((int) materialService.countLowStock());
        
        stats.setTodayInbound((int) materialInboundService.countByDate(today));
        stats.setTodayOutbound((int) materialOutboundService.countByDate(today));
        
        stats.setTotalInspections((int) equipmentInspectionService.count());
        stats.setQualifiedInspections((int) equipmentInspectionService.countByResult("正常"));
        stats.setUnqualifiedInspections((int) equipmentInspectionService.countByResult("异常"));
        
        if (stats.getTotalInspections() > 0) {
            double rate = (double) stats.getQualifiedInspections() / stats.getTotalInspections() * 100;
            stats.setQualificationRate(Math.round(rate * 100.0) / 100.0);
        } else {
            stats.setQualificationRate(0.0);
        }
        
        return stats;
    }
}