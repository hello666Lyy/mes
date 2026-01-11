package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.RoleCreateRequest;
import com.mes.common.dto.RoleQueryRequest;
import com.mes.common.dto.RoleUpdateRequest;
import com.mes.common.entity.SysRole;
import com.mes.common.result.Result;
import com.mes.system.service.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/system/role")
@CrossOrigin(origins = "*")
public class SysRoleController {
    
    @Autowired
    private SysRoleService sysRoleService;
    
    @GetMapping("/list")
    public Result<IPage<SysRole>> getRoleList(RoleQueryRequest request) {
        IPage<SysRole> page = sysRoleService.getRoleList(request);
        return Result.success(page);
    }
    
    @GetMapping("/{id}")
    public Result<SysRole> getRoleById(@PathVariable Long id) {
        SysRole role = sysRoleService.getRoleById(id);
        return Result.success(role);
    }
    
    @PostMapping
    public Result<SysRole> createRole(@RequestBody RoleCreateRequest request) {
        SysRole role = sysRoleService.createRole(request);
        return Result.success(role);
    }
    
    @PutMapping
    public Result<SysRole> updateRole(@RequestBody RoleUpdateRequest request) {
        SysRole role = sysRoleService.updateRole(request);
        return Result.success(role);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteRole(@PathVariable Long id) {
        sysRoleService.deleteRole(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updateRoleStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysRoleService.updateRoleStatus(id, status);
        return Result.success();
    }
}
