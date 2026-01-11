package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.DictTypeCreateRequest;
import com.mes.common.dto.DictTypeQueryRequest;
import com.mes.common.dto.DictTypeUpdateRequest;
import com.mes.common.entity.SysDictType;

public interface SysDictTypeService {
    
    IPage<SysDictType> getDictTypeList(DictTypeQueryRequest request);
    
    SysDictType getDictTypeById(Long id);
    
    SysDictType getDictTypeByType(String dictType);
    
    SysDictType createDictType(DictTypeCreateRequest request);
    
    SysDictType updateDictType(DictTypeUpdateRequest request);
    
    boolean deleteDictType(Long id);
    
    boolean updateDictTypeStatus(Long id, Integer status);
}
