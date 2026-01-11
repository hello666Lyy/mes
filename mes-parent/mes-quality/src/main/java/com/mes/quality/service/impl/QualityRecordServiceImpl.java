package com.mes.quality.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.QualityRecord;
import com.mes.quality.mapper.QualityRecordMapper;
import com.mes.quality.service.QualityRecordService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class QualityRecordServiceImpl extends ServiceImpl<QualityRecordMapper, QualityRecord> implements QualityRecordService {
    
    @Override
    public List<QualityRecord> findByRecordDate(LocalDate date) {
        return baseMapper.findByRecordDate(date);
    }
    
    @Override
    public List<QualityRecord> findByInspectionNo(String inspectionNo) {
        return baseMapper.findByInspectionNo(inspectionNo);
    }
    
    @Override
    public List<QualityRecord> findByRelatedOrderNo(String orderNo) {
        return baseMapper.findByRelatedOrderNo(orderNo);
    }
    
    @Override
    public List<QualityRecord> findByMaterialCode(String materialCode) {
        return baseMapper.findByMaterialCode(materialCode);
    }
    
    @Override
    public List<QualityRecord> findByQualifiedStatus(String status) {
        return baseMapper.findByQualifiedStatus(status);
    }
    
    @Override
    public long countByQualifiedStatus(String status) {
        return baseMapper.countByQualifiedStatus(status);
    }
    
    @Override
    public long countByInspectionResult(String result) {
        return baseMapper.countByInspectionResult(result);
    }
    
    @Override
    public String generateRecordNo() {
        String dateStr = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        String prefix = "QR" + dateStr;
        
        List<QualityRecord> records = baseMapper.selectList(null);
        int count = (int) records.stream()
                .filter(r -> r.getRecordNo() != null && r.getRecordNo().startsWith(prefix))
                .count();
        
        return prefix + String.format("%04d", count + 1);
    }
}
