package com.mes.production.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.ProductionOrder;
import com.mes.production.mapper.ProductionOrderMapper;
import com.mes.production.service.ProductionOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class ProductionOrderServiceImpl extends ServiceImpl<ProductionOrderMapper, ProductionOrder> implements ProductionOrderService {
    
    @Override
    public IPage<ProductionOrder> getOrderList(String orderNo, String productName, String productCode, String status, Integer pageNum, Integer pageSize) {
        Page<ProductionOrder> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<ProductionOrder> wrapper = new LambdaQueryWrapper<>();
        
        if (orderNo != null && !orderNo.isEmpty()) {
            wrapper.like(ProductionOrder::getOrderNo, orderNo);
        }
        
        if (productName != null && !productName.isEmpty()) {
            wrapper.like(ProductionOrder::getProductName, productName);
        }
        
        if (productCode != null && !productCode.isEmpty()) {
            wrapper.like(ProductionOrder::getProductCode, productCode);
        }
        
        if (status != null && !status.isEmpty()) {
            wrapper.eq(ProductionOrder::getStatus, status);
        }
        
        wrapper.orderByDesc(ProductionOrder::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public ProductionOrder getOrderById(Long id) {
        return getById(id);
    }
    
    @Override
    public ProductionOrder getOrderByNo(String orderNo) {
        LambdaQueryWrapper<ProductionOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductionOrder::getOrderNo, orderNo);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public boolean createOrder(ProductionOrder order) {
        if (order.getStatus() == null) {
            order.setStatus("待生产");
        }
        if (order.getCompletedQuantity() == null) {
            order.setCompletedQuantity(0);
        }
        if (order.getPriority() == null) {
            order.setPriority("普通");
        }
        if (order.getUnitPrice() == null) {
            order.setUnitPrice(java.math.BigDecimal.ZERO);
        }
        if (order.getTotalAmount() == null) {
            order.setTotalAmount(java.math.BigDecimal.ZERO);
        }
        
        if (order.getPlanQuantity() != null && order.getUnitPrice() != null) {
            order.setTotalAmount(order.getUnitPrice().multiply(new java.math.BigDecimal(order.getPlanQuantity())));
        }
        
        return save(order);
    }
    
    @Override
    @Transactional
    public boolean updateOrder(ProductionOrder order) {
        ProductionOrder existingOrder = getById(order.getId());
        if (existingOrder == null) {
            throw new RuntimeException("生产订单不存在");
        }
        
        if (order.getOrderNo() != null) {
            existingOrder.setOrderNo(order.getOrderNo());
        }
        if (order.getProductName() != null) {
            existingOrder.setProductName(order.getProductName());
        }
        if (order.getProductCode() != null) {
            existingOrder.setProductCode(order.getProductCode());
        }
        if (order.getProductType() != null) {
            existingOrder.setProductType(order.getProductType());
        }
        if (order.getSpecification() != null) {
            existingOrder.setSpecification(order.getSpecification());
        }
        if (order.getPlanQuantity() != null) {
            existingOrder.setPlanQuantity(order.getPlanQuantity());
            if (existingOrder.getUnitPrice() != null) {
                existingOrder.setTotalAmount(existingOrder.getUnitPrice().multiply(new java.math.BigDecimal(order.getPlanQuantity())));
            }
        }
        if (order.getCompletedQuantity() != null) {
            existingOrder.setCompletedQuantity(order.getCompletedQuantity());
        }
        if (order.getUnitPrice() != null) {
            existingOrder.setUnitPrice(order.getUnitPrice());
            if (existingOrder.getPlanQuantity() != null) {
                existingOrder.setTotalAmount(order.getUnitPrice().multiply(new java.math.BigDecimal(existingOrder.getPlanQuantity())));
            }
        }
        if (order.getPlanStartDate() != null) {
            existingOrder.setPlanStartDate(order.getPlanStartDate());
        }
        if (order.getPlanEndDate() != null) {
            existingOrder.setPlanEndDate(order.getPlanEndDate());
        }
        if (order.getActualStartDate() != null) {
            existingOrder.setActualStartDate(order.getActualStartDate());
        }
        if (order.getActualEndDate() != null) {
            existingOrder.setActualEndDate(order.getActualEndDate());
        }
        if (order.getCustomerId() != null) {
            existingOrder.setCustomerId(order.getCustomerId());
        }
        if (order.getCustomerName() != null) {
            existingOrder.setCustomerName(order.getCustomerName());
        }
        if (order.getPriority() != null) {
            existingOrder.setPriority(order.getPriority());
        }
        if (order.getStatus() != null) {
            existingOrder.setStatus(order.getStatus());
        }
        if (order.getOperator() != null) {
            existingOrder.setOperator(order.getOperator());
        }
        if (order.getRemark() != null) {
            existingOrder.setRemark(order.getRemark());
        }
        
        return updateById(existingOrder);
    }
    
    @Override
    @Transactional
    public boolean deleteOrder(Long id) {
        ProductionOrder order = getById(id);
        if (order == null) {
            throw new RuntimeException("生产订单不存在");
        }
        if (!"待生产".equals(order.getStatus())) {
            throw new RuntimeException("只能删除待生产状态的订单");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean startOrder(Long id) {
        ProductionOrder order = getById(id);
        if (order == null) {
            throw new RuntimeException("生产订单不存在");
        }
        if (!"待生产".equals(order.getStatus())) {
            throw new RuntimeException("只能启动待生产状态的订单");
        }
        
        order.setStatus("生产中");
        order.setActualStartDate(LocalDate.now());
        return updateById(order);
    }
    
    @Override
    @Transactional
    public boolean completeOrder(Long id) {
        ProductionOrder order = getById(id);
        if (order == null) {
            throw new RuntimeException("生产订单不存在");
        }
        if (!"生产中".equals(order.getStatus())) {
            throw new RuntimeException("只能完成生产中状态的订单");
        }
        
        order.setStatus("已完成");
        order.setActualEndDate(LocalDate.now());
        return updateById(order);
    }
    
    @Override
    @Transactional
    public boolean cancelOrder(Long id) {
        ProductionOrder order = getById(id);
        if (order == null) {
            throw new RuntimeException("生产订单不存在");
        }
        if ("已完成".equals(order.getStatus()) || "已取消".equals(order.getStatus())) {
            throw new RuntimeException("无法取消已完成或已取消的订单");
        }
        
        order.setStatus("已取消");
        return updateById(order);
    }
    
    @Override
    public long count() {
        return baseMapper.selectCount(null);
    }
    
    @Override
    public long countByStatus(String status) {
        LambdaQueryWrapper<ProductionOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(ProductionOrder::getStatus, status);
        return baseMapper.selectCount(wrapper);
    }
    
    @Override
    public long countDelayedOrders() {
        LambdaQueryWrapper<ProductionOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.lt(ProductionOrder::getPlanEndDate, LocalDate.now());
        wrapper.in(ProductionOrder::getStatus, "待生产", "生产中");
        return baseMapper.selectCount(wrapper);
    }
}