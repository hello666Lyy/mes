package com.mes.production.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.ProductionOrder;

public interface ProductionOrderService {
    
    IPage<ProductionOrder> getOrderList(String orderNo, String productName, String productCode, String status, Integer pageNum, Integer pageSize);
    
    ProductionOrder getOrderById(Long id);
    
    ProductionOrder getOrderByNo(String orderNo);
    
    boolean createOrder(ProductionOrder order);
    
    boolean updateOrder(ProductionOrder order);
    
    boolean deleteOrder(Long id);
    
    boolean startOrder(Long id);
    
    boolean completeOrder(Long id);
    
    boolean cancelOrder(Long id);
    
    long count();
    
    long countByStatus(String status);
    
    long countDelayedOrders();
}