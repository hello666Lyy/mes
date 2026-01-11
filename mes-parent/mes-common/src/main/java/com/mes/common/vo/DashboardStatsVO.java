package com.mes.common.vo;

import java.io.Serializable;

public class DashboardStatsVO implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Integer totalEquipment;
    
    private Integer runningEquipment;
    
    private Integer faultEquipment;
    
    private Integer maintenanceEquipment;
    
    private Integer totalProductionOrders;
    
    private Integer inProgressOrders;
    
    private Integer completedOrders;
    
    private Integer delayedOrders;
    
    private Integer totalMaterials;
    
    private Integer lowStockMaterials;
    
    private Integer todayInbound;
    
    private Integer todayOutbound;
    
    private Integer totalInspections;
    
    private Integer qualifiedInspections;
    
    private Integer unqualifiedInspections;
    
    private Double qualificationRate;
    
    public Integer getTotalEquipment() {
        return totalEquipment;
    }
    
    public void setTotalEquipment(Integer totalEquipment) {
        this.totalEquipment = totalEquipment;
    }
    
    public Integer getRunningEquipment() {
        return runningEquipment;
    }
    
    public void setRunningEquipment(Integer runningEquipment) {
        this.runningEquipment = runningEquipment;
    }
    
    public Integer getFaultEquipment() {
        return faultEquipment;
    }
    
    public void setFaultEquipment(Integer faultEquipment) {
        this.faultEquipment = faultEquipment;
    }
    
    public Integer getMaintenanceEquipment() {
        return maintenanceEquipment;
    }
    
    public void setMaintenanceEquipment(Integer maintenanceEquipment) {
        this.maintenanceEquipment = maintenanceEquipment;
    }
    
    public Integer getTotalProductionOrders() {
        return totalProductionOrders;
    }
    
    public void setTotalProductionOrders(Integer totalProductionOrders) {
        this.totalProductionOrders = totalProductionOrders;
    }
    
    public Integer getInProgressOrders() {
        return inProgressOrders;
    }
    
    public void setInProgressOrders(Integer inProgressOrders) {
        this.inProgressOrders = inProgressOrders;
    }
    
    public Integer getCompletedOrders() {
        return completedOrders;
    }
    
    public void setCompletedOrders(Integer completedOrders) {
        this.completedOrders = completedOrders;
    }
    
    public Integer getDelayedOrders() {
        return delayedOrders;
    }
    
    public void setDelayedOrders(Integer delayedOrders) {
        this.delayedOrders = delayedOrders;
    }
    
    public Integer getTotalMaterials() {
        return totalMaterials;
    }
    
    public void setTotalMaterials(Integer totalMaterials) {
        this.totalMaterials = totalMaterials;
    }
    
    public Integer getLowStockMaterials() {
        return lowStockMaterials;
    }
    
    public void setLowStockMaterials(Integer lowStockMaterials) {
        this.lowStockMaterials = lowStockMaterials;
    }
    
    public Integer getTodayInbound() {
        return todayInbound;
    }
    
    public void setTodayInbound(Integer todayInbound) {
        this.todayInbound = todayInbound;
    }
    
    public Integer getTodayOutbound() {
        return todayOutbound;
    }
    
    public void setTodayOutbound(Integer todayOutbound) {
        this.todayOutbound = todayOutbound;
    }
    
    public Integer getTotalInspections() {
        return totalInspections;
    }
    
    public void setTotalInspections(Integer totalInspections) {
        this.totalInspections = totalInspections;
    }
    
    public Integer getQualifiedInspections() {
        return qualifiedInspections;
    }
    
    public void setQualifiedInspections(Integer qualifiedInspections) {
        this.qualifiedInspections = qualifiedInspections;
    }
    
    public Integer getUnqualifiedInspections() {
        return unqualifiedInspections;
    }
    
    public void setUnqualifiedInspections(Integer unqualifiedInspections) {
        this.unqualifiedInspections = unqualifiedInspections;
    }
    
    public Double getQualificationRate() {
        return qualificationRate;
    }
    
    public void setQualificationRate(Double qualificationRate) {
        this.qualificationRate = qualificationRate;
    }
}
