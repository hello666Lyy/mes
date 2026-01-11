package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.dto.UserCreateRequest;
import com.mes.common.dto.UserQueryRequest;
import com.mes.common.dto.UserUpdateRequest;
import com.mes.common.entity.SysUser;
import com.mes.system.mapper.SysUserMapper;
import com.mes.system.service.SysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    
    @Override
    public IPage<SysUser> getUserList(UserQueryRequest request) {
        Page<SysUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        
        if (request.getUsername() != null && !request.getUsername().isEmpty()) {
            wrapper.like(SysUser::getUsername, request.getUsername());
        }
        if (request.getRealName() != null && !request.getRealName().isEmpty()) {
            wrapper.like(SysUser::getRealName, request.getRealName());
        }
        if (request.getPhone() != null && !request.getPhone().isEmpty()) {
            wrapper.like(SysUser::getPhone, request.getPhone());
        }
        if (request.getStatus() != null) {
            wrapper.eq(SysUser::getStatus, request.getStatus());
        }
        if (request.getDeptId() != null) {
            wrapper.eq(SysUser::getDeptId, request.getDeptId());
        }
        
        wrapper.orderByDesc(SysUser::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public SysUser getUserById(Long id) {
        return getById(id);
    }
    
    @Override
    public SysUser getUserByUsername(String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        return getOne(wrapper);
    }
    
    @Override
    @Transactional
    public SysUser createUser(UserCreateRequest request) {
        SysUser existingUser = getUserByUsername(request.getUsername());
        if (existingUser != null) {
            throw new RuntimeException("用户名已存在");
        }
        
        SysUser user = new SysUser();
        BeanUtils.copyProperties(request, user);
        
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        
        save(user);
        return user;
    }
    
    @Override
    @Transactional
    public SysUser updateUser(UserUpdateRequest request) {
        SysUser user = getById(request.getId());
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        
        if (request.getUsername() != null && !request.getUsername().equals(user.getUsername())) {
            SysUser existingUser = getUserByUsername(request.getUsername());
            if (existingUser != null) {
                throw new RuntimeException("用户名已存在");
            }
            user.setUsername(request.getUsername());
        }
        
        if (request.getRealName() != null) {
            user.setRealName(request.getRealName());
        }
        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }
        if (request.getPhone() != null) {
            user.setPhone(request.getPhone());
        }
        if (request.getStatus() != null) {
            user.setStatus(request.getStatus());
        }
        if (request.getDeptId() != null) {
            user.setDeptId(request.getDeptId());
        }
        if (request.getPostId() != null) {
            user.setPostId(request.getPostId());
        }
        
        updateById(user);
        return user;
    }
    
    @Override
    @Transactional
    public boolean deleteUser(Long id) {
        SysUser user = getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateUserStatus(Long id, Integer status) {
        SysUser user = getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setStatus(status);
        return updateById(user);
    }
    
    @Override
    @Transactional
    public boolean resetPassword(Long id, String newPassword) {
        SysUser user = getById(id);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        user.setPassword(newPassword);
        return updateById(user);
    }
}
