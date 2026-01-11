package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.UserCreateRequest;
import com.mes.common.dto.UserQueryRequest;
import com.mes.common.dto.UserUpdateRequest;
import com.mes.common.entity.SysUser;
import com.mes.common.result.Result;
import com.mes.system.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system/user")
@CrossOrigin(origins = "*")
public class SysUserController {
    
    @Autowired
    private SysUserService sysUserService;
    
    @GetMapping("/list")
    public Result<IPage<SysUser>> getUserList(UserQueryRequest request) {
        IPage<SysUser> page = sysUserService.getUserList(request);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<SysUser> getUserById(@PathVariable Long id) {
        SysUser user = sysUserService.getUserById(id);
        return Result.success(user);
    }
    
    @PostMapping
    public Result<SysUser> createUser(@RequestBody UserCreateRequest request) {
        SysUser user = sysUserService.createUser(request);
        return Result.success(user);
    }
    
    @PutMapping
    public Result<SysUser> updateUser(@RequestBody UserUpdateRequest request) {
        SysUser user = sysUserService.updateUser(request);
        return Result.success(user);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        sysUserService.deleteUser(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updateUserStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysUserService.updateUserStatus(id, status);
        return Result.success();
    }
    
    @PutMapping("/{id}/password")
    public Result<Void> resetPassword(@PathVariable Long id, @RequestParam String password) {
        sysUserService.resetPassword(id, password);
        return Result.success();
    }
}
