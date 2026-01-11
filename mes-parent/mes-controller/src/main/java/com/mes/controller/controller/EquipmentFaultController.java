package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentFault;
import com.mes.common.result.Result;
import com.mes.equipment.service.EquipmentFaultService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/equipment/fault")
@CrossOrigin(origins = "*")
public class EquipmentFaultController {
    
    @Autowired
    private EquipmentFaultService equipmentFaultService;
    
    @GetMapping("/list")
    public Result<IPage<EquipmentFault>> getFaultList(@RequestParam(required = false) String faultNo,
                                                        @RequestParam(required = false) Long equipmentId,
                                                        @RequestParam(required = false) String equipmentCode,
                                                        @RequestParam(required = false) String equipmentName,
                                                        @RequestParam(required = false) String faultLevel,
                                                        @RequestParam(required = false) String repairResult,
                                                        @RequestParam(defaultValue = "1") Integer pageNum,
                                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<EquipmentFault> page = equipmentFaultService.getFaultList(faultNo, equipmentId, equipmentCode, equipmentName, faultLevel, repairResult, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<EquipmentFault> getFaultById(@PathVariable Long id) {
        EquipmentFault fault = equipmentFaultService.getFaultById(id);
        return Result.success(fault);
    }
    
    @GetMapping("/no/{faultNo}")
    public Result<EquipmentFault> getFaultByNo(@PathVariable String faultNo) {
        EquipmentFault fault = equipmentFaultService.getFaultByNo(faultNo);
        return Result.success(fault);
    }
    
    @PostMapping
    public Result<EquipmentFault> createFault(@RequestBody EquipmentFault fault) {
        equipmentFaultService.createFault(fault);
        return Result.success(fault);
    }
    
    @PutMapping
    public Result<EquipmentFault> updateFault(@RequestBody EquipmentFault fault) {
        equipmentFaultService.updateFault(fault);
        return Result.success(fault);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteFault(@PathVariable Long id) {
        equipmentFaultService.deleteFault(id);
        return Result.success();
    }
    
    @PutMapping("/start/{id}")
    public Result<Void> startRepair(@PathVariable Long id) {
        equipmentFaultService.startRepair(id);
        return Result.success();
    }
    
    @PutMapping("/complete/{id}")
    public Result<Void> completeRepair(@PathVariable Long id) {
        equipmentFaultService.completeRepair(id);
        return Result.success();
    }
}
