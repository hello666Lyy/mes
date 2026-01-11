package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.entity.SysDictData;

import java.util.List;

public interface SysDictDataService {
    
    IPage<SysDictData> getDictDataList(String dictType, String dictLabel, String dictValue, Integer status, Integer pageNum, Integer pageSize);
    
    List<SysDictData> getDictDataByType(String dictType);
    
    SysDictData getDictDataById(Long id);
    
    SysDictData createDictData(SysDictData dictData);
    
    SysDictData updateDictData(SysDictData dictData);
    
    boolean deleteDictData(Long id);
    
    boolean updateDictDataStatus(Long id, Integer status);
}
