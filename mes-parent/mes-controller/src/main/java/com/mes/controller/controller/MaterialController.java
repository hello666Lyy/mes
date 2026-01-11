package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.Material;
import com.mes.common.result.Result;
import com.mes.material.service.MaterialService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/material")
@CrossOrigin(origins = "*")
public class MaterialController {
    
    @Autowired
    private MaterialService materialService;
    
    @GetMapping("/list")
    public Result<IPage<Material>> getMaterialList(@RequestParam(required = false) String materialCode,
                                                     @RequestParam(required = false) String materialName,
                                                     @RequestParam(required = false) String materialType,
                                                     @RequestParam(required = false) Integer status,
                                                     @RequestParam(defaultValue = "1") Integer pageNum,
                                                     @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<Material> page = materialService.getMaterialList(materialCode, materialName, materialType, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<Material> getMaterialById(@PathVariable Long id) {
        Material material = materialService.getMaterialById(id);
        return Result.success(material);
    }
    
    @GetMapping("/code/{materialCode}")
    public Result<Material> getMaterialByCode(@PathVariable String materialCode) {
        Material material = materialService.getMaterialByCode(materialCode);
        return Result.success(material);
    }
    
    @PostMapping
    public Result<Material> createMaterial(@RequestBody Material material) {
        materialService.createMaterial(material);
        return Result.success(material);
    }
    
    @PutMapping
    public Result<Material> updateMaterial(@RequestBody Material material) {
        materialService.updateMaterial(material);
        return Result.success(material);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteMaterial(@PathVariable Long id) {
        materialService.deleteMaterial(id);
        return Result.success();
    }
}