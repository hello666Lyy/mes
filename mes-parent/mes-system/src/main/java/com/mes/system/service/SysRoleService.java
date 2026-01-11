package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.RoleCreateRequest;
import com.mes.common.dto.RoleQueryRequest;
import com.mes.common.dto.RoleUpdateRequest;
import com.mes.common.entity.SysRole;

public interface SysRoleService {
    
    IPage<SysRole> getRoleList(RoleQueryRequest request);
    
    SysRole getRoleById(Long id);
    
    SysRole getRoleByCode(String roleCode);
    
    SysRole createRole(RoleCreateRequest request);
    
    SysRole updateRole(RoleUpdateRequest request);
    
    boolean deleteRole(Long id);
    
    boolean updateRoleStatus(Long id, Integer status);
}
