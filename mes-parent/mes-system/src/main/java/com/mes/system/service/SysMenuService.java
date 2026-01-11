package com.mes.system.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.mes.common.dto.MenuCreateRequest;
import com.mes.common.dto.MenuQueryRequest;
import com.mes.common.dto.MenuUpdateRequest;
import com.mes.common.entity.SysMenu;

import java.util.List;

public interface SysMenuService {
    
    IPage<SysMenu> getMenuList(MenuQueryRequest request);
    
    List<SysMenu> getMenuTree();
    
    SysMenu getMenuById(Long id);
    
    SysMenu createMenu(MenuCreateRequest request);
    
    SysMenu updateMenu(MenuUpdateRequest request);
    
    boolean deleteMenu(Long id);
    
    boolean updateMenuStatus(Long id, Integer status);
}
