package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentMaintenance;
import com.mes.common.result.Result;
import com.mes.equipment.service.EquipmentMaintenanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/equipment/maintenance")
@CrossOrigin(origins = "*")
public class EquipmentMaintenanceController {
    
    @Autowired
    private EquipmentMaintenanceService equipmentMaintenanceService;
    
    @GetMapping("/list")
    public Result<IPage<EquipmentMaintenance>> getMaintenanceList(@RequestParam(required = false) String maintenanceNo,
                                                                    @RequestParam(required = false) Long equipmentId,
                                                                    @RequestParam(required = false) String equipmentCode,
                                                                    @RequestParam(required = false) String equipmentName,
                                                                    @RequestParam(required = false) String maintenanceType,
                                                                    @RequestParam(required = false) String maintenanceResult,
                                                                    @RequestParam(defaultValue = "1") Integer pageNum,
                                                                    @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<EquipmentMaintenance> page = equipmentMaintenanceService.getMaintenanceList(maintenanceNo, equipmentId, equipmentCode, equipmentName, maintenanceType, maintenanceResult, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<EquipmentMaintenance> getMaintenanceById(@PathVariable Long id) {
        EquipmentMaintenance maintenance = equipmentMaintenanceService.getMaintenanceById(id);
        return Result.success(maintenance);
    }
    
    @GetMapping("/no/{maintenanceNo}")
    public Result<EquipmentMaintenance> getMaintenanceByNo(@PathVariable String maintenanceNo) {
        EquipmentMaintenance maintenance = equipmentMaintenanceService.getMaintenanceByNo(maintenanceNo);
        return Result.success(maintenance);
    }
    
    @PostMapping
    public Result<EquipmentMaintenance> createMaintenance(@RequestBody EquipmentMaintenance maintenance) {
        equipmentMaintenanceService.createMaintenance(maintenance);
        return Result.success(maintenance);
    }
    
    @PutMapping
    public Result<EquipmentMaintenance> updateMaintenance(@RequestBody EquipmentMaintenance maintenance) {
        equipmentMaintenanceService.updateMaintenance(maintenance);
        return Result.success(maintenance);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteMaintenance(@PathVariable Long id) {
        equipmentMaintenanceService.deleteMaintenance(id);
        return Result.success();
    }
    
    @PutMapping("/complete/{id}")
    public Result<Void> completeMaintenance(@PathVariable Long id) {
        equipmentMaintenanceService.completeMaintenance(id);
        return Result.success();
    }
}
