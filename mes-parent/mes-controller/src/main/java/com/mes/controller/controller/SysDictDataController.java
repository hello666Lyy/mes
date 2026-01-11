package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.SysDictData;
import com.mes.common.result.Result;
import com.mes.system.service.SysDictDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/dict/data")
@CrossOrigin(origins = "*")
public class SysDictDataController {
    
    @Autowired
    private SysDictDataService sysDictDataService;
    
    @GetMapping("/list")
    public Result<IPage<SysDictData>> getDictDataList(@RequestParam(required = false) String dictType,
                                                       @RequestParam(required = false) String dictLabel,
                                                       @RequestParam(required = false) String dictValue,
                                                       @RequestParam(required = false) Integer status,
                                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<SysDictData> page = sysDictDataService.getDictDataList(dictType, dictLabel, dictValue, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/type/{dictType}")
    public Result<List<SysDictData>> getDictDataByType(@PathVariable String dictType) {
        List<SysDictData> list = sysDictDataService.getDictDataByType(dictType);
        return Result.success(list);
    }
    
    @GetMapping("/{id}")
    public Result<SysDictData> getDictDataById(@PathVariable Long id) {
        SysDictData dictData = sysDictDataService.getDictDataById(id);
        return Result.success(dictData);
    }
    
    @PostMapping
    public Result<SysDictData> createDictData(@RequestBody SysDictData dictData) {
        SysDictData data = sysDictDataService.createDictData(dictData);
        return Result.success(data);
    }
    
    @PutMapping
    public Result<SysDictData> updateDictData(@RequestBody SysDictData dictData) {
        SysDictData data = sysDictDataService.updateDictData(dictData);
        return Result.success(data);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteDictData(@PathVariable Long id) {
        sysDictDataService.deleteDictData(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updateDictDataStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysDictDataService.updateDictDataStatus(id, status);
        return Result.success();
    }
}
