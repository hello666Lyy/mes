package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentInspection;
import com.mes.common.result.Result;
import com.mes.equipment.service.EquipmentInspectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/equipment/inspection")
@CrossOrigin(origins = "*")
public class EquipmentInspectionController {
    
    @Autowired
    private EquipmentInspectionService equipmentInspectionService;
    
    @GetMapping("/list")
    public Result<IPage<EquipmentInspection>> getInspectionList(@RequestParam(required = false) Long equipmentId,
                                                                  @RequestParam(required = false) String equipmentCode,
                                                                  @RequestParam(required = false) String equipmentName,
                                                                  @RequestParam(required = false) String inspectionType,
                                                                  @RequestParam(required = false) String inspectionResult,
                                                                  @RequestParam(defaultValue = "1") Integer pageNum,
                                                                  @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<EquipmentInspection> page = equipmentInspectionService.getInspectionList(equipmentId, equipmentCode, equipmentName, inspectionType, inspectionResult, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<EquipmentInspection> getInspectionById(@PathVariable Long id) {
        EquipmentInspection inspection = equipmentInspectionService.getInspectionById(id);
        return Result.success(inspection);
    }
    
    @PostMapping
    public Result<EquipmentInspection> createInspection(@RequestBody EquipmentInspection inspection) {
        equipmentInspectionService.createInspection(inspection);
        return Result.success(inspection);
    }
    
    @PutMapping
    public Result<EquipmentInspection> updateInspection(@RequestBody EquipmentInspection inspection) {
        equipmentInspectionService.updateInspection(inspection);
        return Result.success(inspection);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteInspection(@PathVariable Long id) {
        equipmentInspectionService.deleteInspection(id);
        return Result.success();
    }
}
