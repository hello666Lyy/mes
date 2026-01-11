package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.DeptCreateRequest;
import com.mes.common.dto.DeptQueryRequest;
import com.mes.common.dto.DeptUpdateRequest;
import com.mes.common.entity.SysDept;

import java.util.List;

public interface SysDeptService {
    
    IPage<SysDept> getDeptList(DeptQueryRequest request);
    
    List<SysDept> getDeptTree();
    
    SysDept getDeptById(Long id);
    
    SysDept getDeptByCode(String deptCode);
    
    SysDept createDept(DeptCreateRequest request);
    
    SysDept updateDept(DeptUpdateRequest request);
    
    boolean deleteDept(Long id);
    
    boolean updateDeptStatus(Long id, Integer status);
}
