package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.MaterialOutbound;
import com.mes.common.result.Result;
import com.mes.material.service.MaterialOutboundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/outbound")
@CrossOrigin(origins = "*")
public class MaterialOutboundController {
    
    @Autowired
    private MaterialOutboundService materialOutboundService;
    
    @GetMapping("/list")
    public Result<IPage<MaterialOutbound>> getOutboundList(@RequestParam(required = false) String materialCode,
                                                             @RequestParam(required = false) String materialName,
                                                             @RequestParam(required = false) String outboundNo,
                                                             @RequestParam(required = false) Integer status,
                                                             @RequestParam(defaultValue = "1") Integer pageNum,
                                                             @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<MaterialOutbound> page = materialOutboundService.getOutboundList(materialCode, materialName, outboundNo, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<MaterialOutbound> getOutboundById(@PathVariable Long id) {
        MaterialOutbound outbound = materialOutboundService.getOutboundById(id);
        return Result.success(outbound);
    }
    
    @GetMapping("/no/{outboundNo}")
    public Result<MaterialOutbound> getOutboundByNo(@PathVariable String outboundNo) {
        MaterialOutbound outbound = materialOutboundService.getOutboundByNo(outboundNo);
        return Result.success(outbound);
    }
    
    @PostMapping
    public Result<MaterialOutbound> createOutbound(@RequestBody MaterialOutbound outbound) {
        materialOutboundService.createOutbound(outbound);
        return Result.success(outbound);
    }
    
    @PutMapping
    public Result<MaterialOutbound> updateOutbound(@RequestBody MaterialOutbound outbound) {
        materialOutboundService.updateOutbound(outbound);
        return Result.success(outbound);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteOutbound(@PathVariable Long id) {
        materialOutboundService.deleteOutbound(id);
        return Result.success();
    }
    
    @PutMapping("/cancel/{id}")
    public Result<Void> cancelOutbound(@PathVariable Long id) {
        materialOutboundService.cancelOutbound(id);
        return Result.success();
    }
}
