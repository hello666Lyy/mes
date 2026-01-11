package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.DictTypeCreateRequest;
import com.mes.common.dto.DictTypeQueryRequest;
import com.mes.common.dto.DictTypeUpdateRequest;
import com.mes.common.entity.SysDictType;
import com.mes.common.result.Result;
import com.mes.system.service.SysDictTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system/dict/type")
@CrossOrigin(origins = "*")
public class SysDictTypeController {
    
    @Autowired
    private SysDictTypeService sysDictTypeService;
    
    @GetMapping("/list")
    public Result<IPage<SysDictType>> getDictTypeList(DictTypeQueryRequest request) {
        IPage<SysDictType> page = sysDictTypeService.getDictTypeList(request);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<SysDictType> getDictTypeById(@PathVariable Long id) {
        SysDictType dictType = sysDictTypeService.getDictTypeById(id);
        return Result.success(dictType);
    }
    
    @GetMapping("/type/{dictType}")
    public Result<SysDictType> getDictTypeByType(@PathVariable String dictType) {
        SysDictType dictTypeEntity = sysDictTypeService.getDictTypeByType(dictType);
        return Result.success(dictTypeEntity);
    }
    
    @PostMapping
    public Result<SysDictType> createDictType(@RequestBody DictTypeCreateRequest request) {
        SysDictType dictType = sysDictTypeService.createDictType(request);
        return Result.success(dictType);
    }
    
    @PutMapping
    public Result<SysDictType> updateDictType(@RequestBody DictTypeUpdateRequest request) {
        SysDictType dictType = sysDictTypeService.updateDictType(request);
        return Result.success(dictType);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteDictType(@PathVariable Long id) {
        sysDictTypeService.deleteDictType(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updateDictTypeStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysDictTypeService.updateDictTypeStatus(id, status);
        return Result.success();
    }
}
