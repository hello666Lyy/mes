package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.dto.RoleCreateRequest;
import com.mes.common.dto.RoleQueryRequest;
import com.mes.common.dto.RoleUpdateRequest;
import com.mes.common.entity.SysRole;
import com.mes.system.mapper.SysRoleMapper;
import com.mes.system.service.SysRoleService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {
    
    @Override
    public IPage<SysRole> getRoleList(RoleQueryRequest request) {
        Page<SysRole> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        
        if (request.getRoleName() != null && !request.getRoleName().isEmpty()) {
            wrapper.like(SysRole::getRoleName, request.getRoleName());
        }
        if (request.getRoleCode() != null && !request.getRoleCode().isEmpty()) {
            wrapper.like(SysRole::getRoleCode, request.getRoleCode());
        }
        if (request.getStatus() != null) {
            wrapper.eq(SysRole::getStatus, request.getStatus());
        }
        
        wrapper.orderByAsc(SysRole::getSort);
        wrapper.orderByDesc(SysRole::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public SysRole getRoleById(Long id) {
        return getById(id);
    }
    
    @Override
    public SysRole getRoleByCode(String roleCode) {
        LambdaQueryWrapper<SysRole> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysRole::getRoleCode, roleCode);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public SysRole createRole(RoleCreateRequest request) {
        SysRole existingRole = getRoleByCode(request.getRoleCode());
        if (existingRole != null) {
            throw new RuntimeException("角色编码已存在");
        }
        
        SysRole role = new SysRole();
        BeanUtils.copyProperties(request, role);
        
        if (role.getSort() == null) {
            role.setSort(0);
        }
        if (role.getStatus() == null) {
            role.setStatus(1);
        }
        
        save(role);
        return role;
    }
    
    @Override
    @Transactional
    public SysRole updateRole(RoleUpdateRequest request) {
        SysRole role = getById(request.getId());
        if (role == null) {
            throw new RuntimeException("角色不存在");
        }
        
        if (request.getRoleCode() != null && !request.getRoleCode().equals(role.getRoleCode())) {
            SysRole existingRole = getRoleByCode(request.getRoleCode());
            if (existingRole != null) {
                throw new RuntimeException("角色编码已存在");
            }
            role.setRoleCode(request.getRoleCode());
        }
        
        if (request.getRoleName() != null) {
            role.setRoleName(request.getRoleName());
        }
        if (request.getDescription() != null) {
            role.setDescription(request.getDescription());
        }
        if (request.getSort() != null) {
            role.setSort(request.getSort());
        }
        if (request.getStatus() != null) {
            role.setStatus(request.getStatus());
        }
        
        updateById(role);
        return role;
    }
    
    @Override
    @Transactional
    public boolean deleteRole(Long id) {
        SysRole role = getById(id);
        if (role == null) {
            throw new RuntimeException("角色不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateRoleStatus(Long id, Integer status) {
        SysRole role = getById(id);
        if (role == null) {
            throw new RuntimeException("角色不存在");
        }
        role.setStatus(status);
        return updateById(role);
    }
}
