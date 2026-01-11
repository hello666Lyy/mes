package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.ProductionProcess;
import com.mes.common.result.Result;
import com.mes.production.service.ProductionProcessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/production/process")
@CrossOrigin(origins = "*")
public class ProductionProcessController {
    
    @Autowired
    private ProductionProcessService productionProcessService;
    
    @GetMapping("/list")
    public Result<IPage<ProductionProcess>> getProcessList(@RequestParam(required = false) String processCode,
                                                               @RequestParam(required = false) String processName,
                                                               @RequestParam(required = false) String processType,
                                                               @RequestParam(required = false) String status,
                                                               @RequestParam(defaultValue = "1") Integer pageNum,
                                                               @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<ProductionProcess> page = productionProcessService.getProcessList(processCode, processName, processType, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<ProductionProcess> getProcessById(@PathVariable Long id) {
        ProductionProcess process = productionProcessService.getProcessById(id);
        return Result.success(process);
    }
    
    @GetMapping("/code/{processCode}")
    public Result<ProductionProcess> getProcessByCode(@PathVariable String processCode) {
        ProductionProcess process = productionProcessService.getProcessByCode(processCode);
        return Result.success(process);
    }
    
    @PostMapping
    public Result<ProductionProcess> createProcess(@RequestBody ProductionProcess process) {
        productionProcessService.createProcess(process);
        return Result.success(process);
    }
    
    @PutMapping
    public Result<ProductionProcess> updateProcess(@RequestBody ProductionProcess process) {
        productionProcessService.updateProcess(process);
        return Result.success(process);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteProcess(@PathVariable Long id) {
        productionProcessService.deleteProcess(id);
        return Result.success();
    }
}
