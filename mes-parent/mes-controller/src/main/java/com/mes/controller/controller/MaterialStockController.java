package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.MaterialStock;
import com.mes.common.result.Result;
import com.mes.material.service.MaterialStockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/stock")
@CrossOrigin(origins = "*")
public class MaterialStockController {
    
    @Autowired
    private MaterialStockService materialStockService;
    
    @GetMapping("/list")
    public Result<IPage<MaterialStock>> getStockList(@RequestParam(required = false) String materialCode,
                                                       @RequestParam(required = false) String materialName,
                                                       @RequestParam(required = false) String materialType,
                                                       @RequestParam(required = false) Integer status,
                                                       @RequestParam(defaultValue = "1") Integer pageNum,
                                                       @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<MaterialStock> page = materialStockService.getStockList(materialCode, materialName, materialType, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<MaterialStock> getStockById(@PathVariable Long id) {
        MaterialStock stock = materialStockService.getStockById(id);
        return Result.success(stock);
    }
    
    @GetMapping("/material/{materialId}")
    public Result<MaterialStock> getStockByMaterialId(@PathVariable Long materialId) {
        MaterialStock stock = materialStockService.getStockByMaterialId(materialId);
        return Result.success(stock);
    }
    
    @PutMapping
    public Result<MaterialStock> updateStock(@RequestBody MaterialStock stock) {
        materialStockService.updateStock(stock);
        return Result.success(stock);
    }
}
