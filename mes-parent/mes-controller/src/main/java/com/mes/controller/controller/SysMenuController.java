package com.mes.controller.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.MenuCreateRequest;
import com.mes.common.dto.MenuQueryRequest;
import com.mes.common.dto.MenuUpdateRequest;
import com.mes.common.entity.SysMenu;
import com.mes.common.result.Result;
import com.mes.system.service.SysMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/system/menu")
@CrossOrigin(origins = "*")
public class SysMenuController {
    
    @Autowired
    private SysMenuService sysMenuService;
    
    @GetMapping("/list")
    public Result<IPage<SysMenu>> getMenuList(MenuQueryRequest request) {
        IPage<SysMenu> page = sysMenuService.getMenuList(request);
        return Result.success(page);
    }
    
    @GetMapping("/tree")
    public Result<List<SysMenu>> getMenuTree() {
        List<SysMenu> tree = sysMenuService.getMenuTree();
        return Result.success(tree);
    }
    
    @GetMapping("/{id}")
    public Result<SysMenu> getMenuById(@PathVariable Long id) {
        SysMenu menu = sysMenuService.getMenuById(id);
        return Result.success(menu);
    }
    
    @PostMapping
    public Result<SysMenu> createMenu(@RequestBody MenuCreateRequest request) {
        SysMenu menu = sysMenuService.createMenu(request);
        return Result.success(menu);
    }
    
    @PutMapping
    public Result<SysMenu> updateMenu(@RequestBody MenuUpdateRequest request) {
        SysMenu menu = sysMenuService.updateMenu(request);
        return Result.success(menu);
    }
    
    @DeleteMapping("/{id}")
    public Result<Void> deleteMenu(@PathVariable Long id) {
        sysMenuService.deleteMenu(id);
        return Result.success();
    }
    
    @PutMapping("/{id}/status")
    public Result<Void> updateMenuStatus(@PathVariable Long id, @RequestParam Integer status) {
        sysMenuService.updateMenuStatus(id, status);
        return Result.success();
    }
}
