package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.dto.DictTypeCreateRequest;
import com.mes.common.dto.DictTypeQueryRequest;
import com.mes.common.dto.DictTypeUpdateRequest;
import com.mes.common.entity.SysDictType;
import com.mes.system.mapper.SysDictTypeMapper;
import com.mes.system.service.SysDictTypeService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SysDictTypeServiceImpl extends ServiceImpl<SysDictTypeMapper, SysDictType> implements SysDictTypeService {
    
    @Override
    public IPage<SysDictType> getDictTypeList(DictTypeQueryRequest request) {
        Page<SysDictType> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysDictType> wrapper = new LambdaQueryWrapper<>();
        
        if (request.getDictName() != null && !request.getDictName().isEmpty()) {
            wrapper.like(SysDictType::getDictName, request.getDictName());
        }
        if (request.getDictType() != null && !request.getDictType().isEmpty()) {
            wrapper.like(SysDictType::getDictType, request.getDictType());
        }
        if (request.getStatus() != null) {
            wrapper.eq(SysDictType::getStatus, request.getStatus());
        }
        
        wrapper.orderByDesc(SysDictType::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public SysDictType getDictTypeById(Long id) {
        return getById(id);
    }
    
    @Override
    public SysDictType getDictTypeByType(String dictType) {
        LambdaQueryWrapper<SysDictType> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysDictType::getDictType, dictType);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public SysDictType createDictType(DictTypeCreateRequest request) {
        SysDictType existingDictType = getDictTypeByType(request.getDictType());
        if (existingDictType != null) {
            throw new RuntimeException("字典类型已存在");
        }
        
        SysDictType dictType = new SysDictType();
        BeanUtils.copyProperties(request, dictType);
        
        if (dictType.getStatus() == null) {
            dictType.setStatus(1);
        }
        
        save(dictType);
        return dictType;
    }
    
    @Override
    @Transactional
    public SysDictType updateDictType(DictTypeUpdateRequest request) {
        SysDictType dictType = getById(request.getId());
        if (dictType == null) {
            throw new RuntimeException("字典类型不存在");
        }
        
        if (request.getDictType() != null && !request.getDictType().equals(dictType.getDictType())) {
            SysDictType existingDictType = getDictTypeByType(request.getDictType());
            if (existingDictType != null) {
                throw new RuntimeException("字典类型已存在");
            }
            dictType.setDictType(request.getDictType());
        }
        
        if (request.getDictName() != null) {
            dictType.setDictName(request.getDictName());
        }
        if (request.getDescription() != null) {
            dictType.setDescription(request.getDescription());
        }
        if (request.getStatus() != null) {
            dictType.setStatus(request.getStatus());
        }
        
        updateById(dictType);
        return dictType;
    }
    
    @Override
    @Transactional
    public boolean deleteDictType(Long id) {
        SysDictType dictType = getById(id);
        if (dictType == null) {
            throw new RuntimeException("字典类型不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateDictTypeStatus(Long id, Integer status) {
        SysDictType dictType = getById(id);
        if (dictType == null) {
            throw new RuntimeException("字典类型不存在");
        }
        dictType.setStatus(status);
        return updateById(dictType);
    }
}
