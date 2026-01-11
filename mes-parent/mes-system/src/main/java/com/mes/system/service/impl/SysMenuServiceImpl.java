package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mes.common.dto.MenuCreateRequest;
import com.mes.common.dto.MenuQueryRequest;
import com.mes.common.dto.MenuUpdateRequest;
import com.mes.common.entity.SysMenu;
import com.mes.system.mapper.SysMenuMapper;
import com.mes.system.service.SysMenuService;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class SysMenuServiceImpl extends ServiceImpl<SysMenuMapper, SysMenu> implements SysMenuService {
    
    @Override
    public IPage<SysMenu> getMenuList(MenuQueryRequest request) {
        Page<SysMenu> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        
        if (request.getMenuName() != null && !request.getMenuName().isEmpty()) {
            wrapper.like(SysMenu::getMenuName, request.getMenuName());
        }
        if (request.getMenuType() != null && !request.getMenuType().isEmpty()) {
            wrapper.eq(SysMenu::getMenuType, request.getMenuType());
        }
        if (request.getStatus() != null) {
            wrapper.eq(SysMenu::getStatus, request.getStatus());
        }
        if (request.getParentId() != null) {
            wrapper.eq(SysMenu::getParentId, request.getParentId());
        }
        
        wrapper.orderByAsc(SysMenu::getSort);
        wrapper.orderByDesc(SysMenu::getCreateTime);
        
        return page(page, wrapper);
    }
    
    @Override
    public List<SysMenu> getMenuTree() {
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getStatus, 1);
        wrapper.orderByAsc(SysMenu::getSort);
        
        List<SysMenu> allMenus = list(wrapper);
        return buildMenuTree(allMenus, 0L);
    }
    
    private List<SysMenu> buildMenuTree(List<SysMenu> allMenus, Long parentId) {
        List<SysMenu> tree = new ArrayList<>();
        for (SysMenu menu : allMenus) {
            if (menu.getParentId().equals(parentId)) {
                List<SysMenu> children = buildMenuTree(allMenus, menu.getId());
                menu.setChildren(children);
                tree.add(menu);
            }
        }
        return tree;
    }
    
    @Override
    public SysMenu getMenuById(Long id) {
        return getById(id);
    }
    
    @Override
    @Transactional
    public SysMenu createMenu(MenuCreateRequest request) {
        SysMenu menu = new SysMenu();
        BeanUtils.copyProperties(request, menu);
        
        if (menu.getSort() == null) {
            menu.setSort(0);
        }
        if (menu.getStatus() == null) {
            menu.setStatus(1);
        }
        
        save(menu);
        return menu;
    }
    
    @Override
    @Transactional
    public SysMenu updateMenu(MenuUpdateRequest request) {
        SysMenu menu = getById(request.getId());
        if (menu == null) {
            throw new RuntimeException("菜单不存在");
        }
        
        if (request.getParentId() != null) {
            if (request.getParentId().equals(request.getId())) {
                throw new RuntimeException("父菜单不能是自己");
            }
            menu.setParentId(request.getParentId());
        }
        if (request.getMenuName() != null) {
            menu.setMenuName(request.getMenuName());
        }
        if (request.getMenuType() != null) {
            menu.setMenuType(request.getMenuType());
        }
        if (request.getPath() != null) {
            menu.setPath(request.getPath());
        }
        if (request.getComponent() != null) {
            menu.setComponent(request.getComponent());
        }
        if (request.getIcon() != null) {
            menu.setIcon(request.getIcon());
        }
        if (request.getSort() != null) {
            menu.setSort(request.getSort());
        }
        if (request.getStatus() != null) {
            menu.setStatus(request.getStatus());
        }
        
        updateById(menu);
        return menu;
    }
    
    @Override
    @Transactional
    public boolean deleteMenu(Long id) {
        SysMenu menu = getById(id);
        if (menu == null) {
            throw new RuntimeException("菜单不存在");
        }
        
        LambdaQueryWrapper<SysMenu> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysMenu::getParentId, id);
        long childCount = count(wrapper);
        if (childCount > 0) {
            throw new RuntimeException("该菜单下存在子菜单，无法删除");
        }
        
        return removeById(id);
    }
    
    @Override
    @Transactional
    public boolean updateMenuStatus(Long id, Integer status) {
        SysMenu menu = getById(id);
        if (menu == null) {
            throw new RuntimeException("菜单不存在");
        }
        menu.setStatus(status);
        return updateById(menu);
    }
}
