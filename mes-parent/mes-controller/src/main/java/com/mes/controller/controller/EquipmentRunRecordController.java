package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.EquipmentRunRecord;
import com.mes.common.result.Result;
import com.mes.equipment.service.EquipmentRunRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/equipment/run-record")
@CrossOrigin(origins = "*")
public class EquipmentRunRecordController {
    
    @Autowired
    private EquipmentRunRecordService equipmentRunRecordService;
    
    @GetMapping("/list")
    public Result<IPage<EquipmentRunRecord>> getRunRecordList(@RequestParam(required = false) Long equipmentId,
                                                                 @RequestParam(required = false) String runDate,
                                                                 @RequestParam(required = false) String runStatus,
                                                                 @RequestParam(defaultValue = "1") Integer pageNum,
                                                                 @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<EquipmentRunRecord> page = equipmentRunRecordService.getRunRecordList(equipmentId, runDate, runStatus, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<EquipmentRunRecord> getRunRecordById(@PathVariable Long id) {
        EquipmentRunRecord runRecord = equipmentRunRecordService.getRunRecordById(id);
        return Result.success(runRecord);
    }
    
    @PostMapping
    public Result<EquipmentRunRecord> createRunRecord(@RequestBody EquipmentRunRecord runRecord) {
        equipmentRunRecordService.createRunRecord(runRecord);
        return Result.success(runRecord);
    }
    
    @PutMapping
    public Result<EquipmentRunRecord> updateRunRecord(@RequestBody EquipmentRunRecord runRecord) {
        equipmentRunRecordService.updateRunRecord(runRecord);
        return Result.success(runRecord);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteRunRecord(@PathVariable Long id) {
        equipmentRunRecordService.deleteRunRecord(id);
        return Result.success();
    }
}
