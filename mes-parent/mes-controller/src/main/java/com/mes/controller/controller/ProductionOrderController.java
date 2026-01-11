package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.ProductionOrder;
import com.mes.common.result.Result;
import com.mes.production.service.ProductionOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/mes/production/order")
@CrossOrigin(origins = "*")
public class ProductionOrderController {
    
    @Autowired
    private ProductionOrderService productionOrderService;
    
    @GetMapping("/list")
    public Result<IPage<ProductionOrder>> getOrderList(@RequestParam(required = false) String orderNo,
                                                          @RequestParam(required = false) String productName,
                                                          @RequestParam(required = false) String productCode,
                                                          @RequestParam(required = false) String status,
                                                          @RequestParam(defaultValue = "1") Integer pageNum,
                                                          @RequestParam(defaultValue = "10") Integer pageSize) {
        IPage<ProductionOrder> page = productionOrderService.getOrderList(orderNo, productName, productCode, status, pageNum, pageSize);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<ProductionOrder> getOrderById(@PathVariable Long id) {
        ProductionOrder order = productionOrderService.getOrderById(id);
        return Result.success(order);
    }
    
    @GetMapping("/no/{orderNo}")
    public Result<ProductionOrder> getOrderByNo(@PathVariable String orderNo) {
        ProductionOrder order = productionOrderService.getOrderByNo(orderNo);
        return Result.success(order);
    }
    
    @PostMapping
    public Result<ProductionOrder> createOrder(@RequestBody ProductionOrder order) {
        productionOrderService.createOrder(order);
        return Result.success(order);
    }
    
    @PutMapping
    public Result<ProductionOrder> updateOrder(@RequestBody ProductionOrder order) {
        productionOrderService.updateOrder(order);
        return Result.success(order);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteOrder(@PathVariable Long id) {
        productionOrderService.deleteOrder(id);
        return Result.success();
    }
    
    @PutMapping("/start/{id}")
    public Result<Void> startOrder(@PathVariable Long id) {
        productionOrderService.startOrder(id);
        return Result.success();
    }
    
    @PutMapping("/complete/{id}")
    public Result<Void> completeOrder(@PathVariable Long id) {
        productionOrderService.completeOrder(id);
        return Result.success();
    }
    
    @PutMapping("/cancel/{id}")
    public Result<Void> cancelOrder(@PathVariable Long id) {
        productionOrderService.cancelOrder(id);
        return Result.success();
    }
}
