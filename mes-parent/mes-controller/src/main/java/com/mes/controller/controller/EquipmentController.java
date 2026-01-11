package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.Equipment;
import com.mes.common.result.Result;
import com.mes.equipment.service.EquipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/equipment")
@CrossOrigin(origins = "*")
public class EquipmentController {
    
    @Autowired
    private EquipmentService equipmentService;
    
    @GetMapping("/list")
    public Result<IPage<Equipment>> getEquipmentList(@RequestParam(required = false) String equipmentCode,
                                                        @RequestParam(required = false) String equipmentName,
                                                        @RequestParam(required = false) String equipmentType,
                                                        @RequestParam(required = false) String status,
                                                        @RequestParam(defaultValue = "1") Integer pageNum,
                                                        @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<Equipment> page = equipmentService.getEquipmentList(equipmentCode, equipmentName, equipmentType, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<Equipment> getEquipmentById(@PathVariable Long id) {
        Equipment equipment = equipmentService.getEquipmentById(id);
        return Result.success(equipment);
    }
    
    @GetMapping("/code/{equipmentCode}")
    public Result<Equipment> getEquipmentByCode(@PathVariable String equipmentCode) {
        Equipment equipment = equipmentService.getEquipmentByCode(equipmentCode);
        return Result.success(equipment);
    }
    
    @PostMapping
    public Result<Equipment> createEquipment(@RequestBody Equipment equipment) {
        equipmentService.createEquipment(equipment);
        return Result.success(equipment);
    }
    
    @PutMapping
    public Result<Equipment> updateEquipment(@RequestBody Equipment equipment) {
        equipmentService.updateEquipment(equipment);
        return Result.success(equipment);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteEquipment(@PathVariable Long id) {
        equipmentService.deleteEquipment(id);
        return Result.success();
    }
    
    @PutMapping("/status/{id}")
    public Result<Void> updateEquipmentStatus(@PathVariable Long id, @RequestParam String status) {
        equipmentService.updateEquipmentStatus(id, status);
        return Result.success();
    }
}
