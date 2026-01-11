package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.MaterialInbound;
import com.mes.common.result.Result;
import com.mes.material.service.MaterialInboundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/inbound")
@CrossOrigin(origins = "*")
public class MaterialInboundController {
    
    @Autowired
    private MaterialInboundService materialInboundService;
    
    @GetMapping("/list")
    public Result<IPage<MaterialInbound>> getInboundList(@RequestParam(required = false) String materialCode,
                                                           @RequestParam(required = false) String materialName,
                                                           @RequestParam(required = false) String inboundNo,
                                                           @RequestParam(required = false) Integer status,
                                                           @RequestParam(defaultValue = "1") Integer pageNum,
                                                           @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<MaterialInbound> page = materialInboundService.getInboundList(materialCode, materialName, inboundNo, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<MaterialInbound> getInboundById(@PathVariable Long id) {
        MaterialInbound inbound = materialInboundService.getInboundById(id);
        return Result.success(inbound);
    }
    
    @GetMapping("/no/{inboundNo}")
    public Result<MaterialInbound> getInboundByNo(@PathVariable String inboundNo) {
        MaterialInbound inbound = materialInboundService.getInboundByNo(inboundNo);
        return Result.success(inbound);
    }
    
    @PostMapping
    public Result<MaterialInbound> createInbound(@RequestBody MaterialInbound inbound) {
        materialInboundService.createInbound(inbound);
        return Result.success(inbound);
    }
    
    @PutMapping
    public Result<MaterialInbound> updateInbound(@RequestBody MaterialInbound inbound) {
        materialInboundService.updateInbound(inbound);
        return Result.success(inbound);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteInbound(@PathVariable Long id) {
        materialInboundService.deleteInbound(id);
        return Result.success();
    }
    
    @PutMapping("/cancel/{id}")
    public Result<Void> cancelInbound(@PathVariable Long id) {
        materialInboundService.cancelInbound(id);
        return Result.success();
    }
}
