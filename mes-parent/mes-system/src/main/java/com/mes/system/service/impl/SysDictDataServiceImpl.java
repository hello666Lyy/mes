package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.entity.SysDictData;
import com.mes.system.mapper.SysDictDataMapper;
import com.mes.system.service.SysDictDataService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SysDictDataServiceImpl extends ServiceImpl<SysDictDataMapper, SysDictData> implements SysDictDataService {
    
    @Override
    public IPage<SysDictData> getDictDataList(String dictType, String dictLabel, String dictValue, Integer status, Integer pageNum, Integer pageSize) {
        Page<SysDictData> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<SysDictData> wrapper = new LambdaQueryWrapper<>();
        
        if (dictType != null && !dictType.isEmpty()) {
            wrapper.eq(SysDictData::getDictType, dictType);
        }
        
        if (dictLabel != null && !dictLabel.isEmpty()) {
            wrapper.like(SysDictData::getDictLabel, dictLabel);
        }
        
        if (dictValue != null && !dictValue.isEmpty()) {
            wrapper.like(SysDictData::getDictValue, dictValue);
        }
        
        if (status != null) {
            wrapper.eq(SysDictData::getStatus, status);
        }
        
        wrapper.orderByAsc(SysDictData::getSort);
        wrapper.orderByDesc(SysDictData::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public List<SysDictData> getDictDataByType(String dictType) {
        LambdaQueryWrapper<SysDictData> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDictData::getDictType, dictType);
        wrapper.eq(SysDictData::getStatus, 1);
        wrapper.orderByAsc(SysDictData::getSort);
        return list(wrapper);
    }
    
    @Override
    public SysDictData getDictDataById(Long id) {
        return getById(id);
    }
    
    @Override
    @Transactional
    public SysDictData createDictData(SysDictData dictData) {
        if (dictData.getSort() == null) {
            dictData.setSort(0);
        }
        if (dictData.getStatus() == null) {
            dictData.setStatus(1);
        }
        if (dictData.getIsDefault() == null) {
            dictData.setIsDefault(0);
        }
        
        save(dictData);
        return dictData;
    }
    
    @Override
    @Transactional
    public SysDictData updateDictData(SysDictData dictData) {
        SysDictData existingDictData = getById(dictData.getId());
        if (existingDictData == null) {
            throw new RuntimeException("字典数据不存在");
        }
        
        if (dictData.getDictLabel() != null) {
            existingDictData.setDictLabel(dictData.getDictLabel());
        }
        if (dictData.getDictValue() != null) {
            existingDictData.setDictValue(dictData.getDictValue());
        }
        if (dictData.getDictType() != null) {
            existingDictData.setDictType(dictData.getDictType());
        }
        if (dictData.getSort() != null) {
            existingDictData.setSort(dictData.getSort());
        }
        if (dictData.getCssClass() != null) {
            existingDictData.setCssClass(dictData.getCssClass());
        }
        if (dictData.getListClass() != null) {
            existingDictData.setListClass(dictData.getListClass());
        }
        if (dictData.getIsDefault() != null) {
            existingDictData.setIsDefault(dictData.getIsDefault());
        }
        if (dictData.getStatus() != null) {
            existingDictData.setStatus(dictData.getStatus());
        }
        
        updateById(existingDictData);
        return existingDictData;
    }
    
    @Override
    @Transactional
    public boolean deleteDictData(Long id) {
        SysDictData dictData = getById(id);
        if (dictData == null) {
            throw new RuntimeException("字典数据不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateDictDataStatus(Long id, Integer status) {
        SysDictData dictData = getById(id);
        if (dictData == null) {
            throw new RuntimeException("字典数据不存在");
        }
        dictData.setStatus(status);
        return updateById(dictData);
    }
}
