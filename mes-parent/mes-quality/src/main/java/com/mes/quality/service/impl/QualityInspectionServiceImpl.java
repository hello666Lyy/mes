package com.mes.quality.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.QualityInspection;
import com.mes.quality.mapper.QualityInspectionMapper;
import com.mes.quality.service.QualityInspectionService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class QualityInspectionServiceImpl extends ServiceImpl<QualityInspectionMapper, QualityInspection> implements QualityInspectionService {
    
    @Override
    public List<QualityInspection> findByInspectionDate(LocalDate date) {
        return baseMapper.findByInspectionDate(date);
    }
    
    @Override
    public List<QualityInspection> findByInspectionResult(String result) {
        return baseMapper.findByInspectionResult(result);
    }
    
    @Override
    public List<QualityInspection> findByRelatedOrderNo(String orderNo) {
        return baseMapper.findByRelatedOrderNo(orderNo);
    }
    
    @Override
    public List<QualityInspection> findByMaterialCode(String materialCode) {
        return baseMapper.findByMaterialCode(materialCode);
    }
    
    @Override
    public long countByResult(String result) {
        return baseMapper.countByResult(result);
    }
    
    @Override
    public long countByStatus(String status) {
        return baseMapper.countByStatus(status);
    }
    
    @Override
    public String generateInspectionNo() {
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String prefix = "QI" + dateStr;
        
        List<QualityInspection> inspections = baseMapper.selectList(null);
        int count = (int) inspections.stream()
                .filter(i -> i.getInspectionNo() != null && i.getInspectionNo().startsWith(prefix))
                .count();
        
        return prefix + String.format("%04d", count + 1);
    }
}
