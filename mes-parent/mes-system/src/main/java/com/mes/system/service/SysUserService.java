package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.UserCreateRequest;
import com.mes.common.dto.UserQueryRequest;
import com.mes.common.dto.UserUpdateRequest;
import com.mes.common.entity.SysUser;

public interface SysUserService {
    
    IPage<SysUser> getUserList(UserQueryRequest request);
    
    SysUser getUserById(Long id);
    
    SysUser getUserByUsername(String username);
    
    SysUser createUser(UserCreateRequest request);
    
    SysUser updateUser(UserUpdateRequest request);
    
    boolean deleteUser(Long id);
    
    boolean updateUserStatus(Long id, Integer status);
    
    boolean resetPassword(Long id, String newPassword);
}
