package com.mes.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.mes.common.dto.LoginRequest;
import com.mes.common.dto.LoginResponse;
import com.mes.common.dto.SysMenuVO;
import com.mes.common.entity.SysMenu;
import com.mes.common.entity.SysRole;
import com.mes.common.entity.SysUser;
import com.mes.common.util.JwtUtil;
import com.mes.system.mapper.SysMenuMapper;
import com.mes.system.mapper.SysRoleMapper;
import com.mes.system.mapper.SysUserMapper;
import com.mes.system.service.LoginService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LoginServiceImpl implements LoginService {
    
    @Autowired
    private SysUserMapper sysUserMapper;
    
    @Autowired
    private SysRoleMapper sysRoleMapper;
    
    @Autowired
    private SysMenuMapper sysMenuMapper;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, loginRequest.getUsername());
        wrapper.eq(SysUser::getPassword, loginRequest.getPassword());
        wrapper.eq(SysUser::getStatus, 1);
        
        SysUser user = sysUserMapper.selectOne(wrapper);
        
        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }
        
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        
        List<SysRole> roles = sysRoleMapper.selectList(
            new LambdaQueryWrapper<SysRole>()
                .inSql(SysRole::getId, 
                    "SELECT role_id FROM sys_user_role WHERE user_id = " + user.getId())
                .eq(SysRole::getStatus, 1)
        );
        
        List<String> roleNames = roles.stream()
            .map(SysRole::getRoleCode)
            .collect(Collectors.toList());
        
        List<SysMenu> menus = sysMenuMapper.selectMenusByUserId(user.getId());
        List<SysMenuVO> menuTree = buildMenuTree(menus, 0L);
        
        LoginResponse response = new LoginResponse();
        response.setToken(token);
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setRealName(user.getRealName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRoles(roleNames);
        response.setMenus(menuTree);
        
        return response;
    }
    
    @Override
    public void logout(String token) {
        
    }
    
    private List<SysMenuVO> buildMenuTree(List<SysMenu> menus, Long parentId) {
        List<SysMenuVO> result = new ArrayList<>();
        for (SysMenu menu : menus) {
            if (menu.getParentId().equals(parentId)) {
                SysMenuVO vo = new SysMenuVO();
                BeanUtils.copyProperties(menu, vo);
                vo.setChildren(buildMenuTree(menus, menu.getId()));
                result.add(vo);
            }
        }
        return result;
    }
}
